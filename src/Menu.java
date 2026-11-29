import java.util.Scanner;
import java.io.IOException;

public class Menu {
    private Scanner scanner;
    private Game[] games;
    public static final String PICKS_FILE = "data/picks.csv";


    public Menu(Scanner scanner, Game[] games) {
        this.scanner = scanner;
        this.games = games;
    }

    // Used for the menu and every numeric question, so input checking is in one
    // place and callers always get a valid number.
    public int askInput(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                int value = Integer.parseInt(input.trim());
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.println("Invalid choice. Please enter a number between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter a number.");
            }
        }
    }

    private void viewGames() {
        if (games.length == 0) {
            System.out.println("No games loaded.");
            return;
        }
        System.out.println("Games:");
        for (int i = 0; i < games.length; i++) {
            System.out.println((i + 1) + ". " + games[i].getAwayTeam() + " at " + games[i].getHomeTeam());
        }
    }

    private void makePick() {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine().toLowerCase().trim();
        while (name.isEmpty() || name.contains(",")) {
            System.out.println("Invalid name. Please enter a valid name.");
            System.out.print("Enter your name: ");
            // Names are lowercased and trimmed so "Alex" and "alex" count as one player.
            // Commas are rejected because picks.csv is split on commas.
            name = scanner.nextLine().toLowerCase().trim();
        }
        if (games.length == 0) {
            System.out.println("No games loaded.");
            return;
        }
        viewGames();
        int gameIndex = askInput("Enter the game number: ", 1, games.length) - 1;
        // Reads the saved file (not memory) so a pick made earlier in this session is
        // also caught as a duplicate.
        try {
            for(Picks p : Main.readPicksData(PICKS_FILE)) {
                if (p.getName().equals(name) && p.getGameId().equals(games[gameIndex].getGameId())) {
                    System.out.println("You have already made a pick for this game.");
                    return;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading picks data: " + e.getMessage());
            return;
        }
        
        String gameId = games[gameIndex].getGameId();
        System.out.print("Enter your pick (home or away team): ");

        // Team abbreviations are uppercase in week.csv, and scoring compares them with
        // equals, so picks are stored in uppercase too.
        String pick = scanner.nextLine().toUpperCase();

        while (!pick.equalsIgnoreCase(games[gameIndex].getHomeTeam()) && !pick.equalsIgnoreCase(games[gameIndex].getAwayTeam())) {
            System.out.println("Invalid pick. Please enter either the home team or the away team.");
            System.out.print("Enter your pick (home or away team): ");
            pick = scanner.nextLine().toUpperCase();
        }
        int confidence = askInput("Enter your confidence level (1-5): ", 1, 5);

        Picks userPick = new Picks(name, gameId, pick, confidence);
        try {
            Main.writePicksData(userPick, PICKS_FILE);
            System.out.println("Pick saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving pick: " + e.getMessage());
        }
    }


    public void run() {
        while (true) {
            System.out.println("Menu:");
            System.out.println("1. View Games");
            System.out.println("2. Make a Pick");
            System.out.println("3. View Leaderboard");
            System.out.println("4. Exit");
            int choice = askInput("Enter your choice: ", 1, 4);
            

            switch (choice) {
                case 1:
                    viewGames();
                    break;
                case 2:
                    makePick();
                    break;
                case 3:
                    try {
                        // Reads the file each time so picks made during this session appear.
                        Leaderboard.printStandings(Leaderboard.buildStandings(Main.readPicksData(PICKS_FILE), games));
                    } catch (IOException e) {
                        System.out.println("Error reading picks data: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
            }
        }
    }
}
