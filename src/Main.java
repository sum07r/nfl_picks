import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        Game[] games = readGameData("data/week.csv");
        Menu menu = new Menu(scanner, games);
        menu.run();
    }


    // Shared by both loaders so each CSV is read the same way
    public static ArrayList<String> readAllLines(String path) throws IOException {
        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line = br.readLine();
            while (line != null) {
                lines.add(line);
                line = br.readLine();
            }
        } catch (IOException e) {
            throw e;
        } 
        return lines;
        
    }
    
    
    // A missing games file is reported and treated as "no games", so the menu still
    // starts and can tell the player what is wrong.
    public static Game[] readGameData(String filePath) throws IOException {
        ArrayList<Game> games = new ArrayList<>();
        ArrayList<String> lines;
        try {
            lines = readAllLines(filePath);
        } catch (FileNotFoundException e) {
            System.out.println("Game data file not found: " + filePath);
            return new Game[0];
        }
        for (int i = 1; i < lines.size(); i++) {
            if (lines.get(i).trim().isEmpty()) {
                continue; 
            }
            String[] gameData = lines.get(i).split(",");   
            // The CSV lists the away team first, but Game takes the home team first, so the
            // team and score columns are passed in swapped on purpose.
            Game game = new Game(gameData[0], gameData[5], gameData[3], gameData[1], gameData[2], Integer.parseInt(gameData[6]), Integer.parseInt(gameData[4]), gameData[7]);
            games.add(game);
        }
        return games.toArray(new Game[0]);
    }
        

    // Appends one pick per call, so earlier picks are never rewritten. Whether the
    // file exists has to be checked before the writer opens it, because opening in
    // append mode creates the file.
    public static void writePicksData(Picks pick, String filePath) throws IOException {
        File file = new File(filePath);
        boolean isNew = !file.exists();
        try (PrintWriter out = new PrintWriter(new FileWriter(file, true))) {
            if (isNew) {
                out.println("Name,Game ID,Pick,Confidence");
            }
            out.println(pick.toCsv());

        } finally{
        }
    }


    public static Picks[] readPicksData(String filePath) throws IOException {
        ArrayList<Picks> picks = new ArrayList<>();
        ArrayList<String> lines;
        try {
            lines = readAllLines(filePath);
        // No file means nobody has saved a pick yet (first run), so this returns
        // an empty array instead of failing.    
        } catch (FileNotFoundException e) {
            return new Picks[0];
        } 
        for (int i = 1; i < lines.size(); i++) {
            if (lines.get(i).trim().isEmpty()) {
                continue; 
            }
            String[] pickData = lines.get(i).split(",");
            Picks pick = new Picks(pickData[0], pickData[1], pickData[2], Integer.parseInt(pickData[3]));
            picks.add(pick);
        }
        
        return picks.toArray(new Picks[0]);
    }

        
}