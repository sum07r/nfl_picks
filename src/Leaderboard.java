import java.util.ArrayList;
import java.util.HashMap;

public class Leaderboard {


    
    public static ArrayList<PlayerScore> buildStandings(Picks[] picks, Game[] games) {
        HashMap<String, Game> gameMap = new HashMap<>();
        HashMap<String, PlayerScore> playerScores = new HashMap<>();


        
        for (Game game : games) {
            gameMap.put(game.getGameId(), game);
        }

        for (Picks pick : picks) {
            Game game = gameMap.get(pick.getGameId());
            if (game == null) {
                continue;
            }
            PlayerScore playerScore = playerScores.get(pick.getName());
            if (playerScore == null) {
                playerScore = new PlayerScore(pick.getName(), 0, 0);
                playerScores.put(pick.getName(), playerScore);
            }
            playerScore.addTotal();
            if (pick.getPick().equals(game.getWinner())) {
                playerScore.addCorrect();
            }
        }
        ArrayList<PlayerScore> standings = new ArrayList<>(playerScores.values());
        standings.sort((a, b) -> {
            int percentageComparison = Double.compare(b.getPercentage(), a.getPercentage());
            if (percentageComparison != 0) {
                return percentageComparison;
            }
            return Integer.compare(b.getCorrect(), a.getCorrect());
        });

        return standings;
    }

    public static void printStandings(ArrayList<PlayerScore> standings) {
        System.out.println("Leaderboard:");
        int rank = 1;
        for (PlayerScore playerScore : standings) {
            System.out.printf("%d. %-10s %d/%d (%.1f%%)%n", rank, playerScore.getName(), playerScore.getCorrect(), playerScore.getTotal(), playerScore.getPercentage());
            rank++;
        }
    }
}
