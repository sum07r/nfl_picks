import java.util.ArrayList;
import java.util.HashMap;

public class Leaderboard {


    // Only calculates so the scoring doesn't depend on how the standings are displayed.
    public static ArrayList<PlayerScore> buildStandings(Picks[] picks, Game[] games) {
        HashMap<String, Game> gameMap = new HashMap<>();
        HashMap<String, PlayerScore> playerScores = new HashMap<>();


        
        for (Game game : games) {
            gameMap.put(game.getGameId(), game);
        }

        for (Picks pick : picks) {
            Game game = gameMap.get(pick.getGameId());
            // A pick for a game that isn't in week.csv can't be scored, so it is skipped instead of counting against the player.
            if (game == null) {
                continue;
            }
            PlayerScore playerScore = playerScores.get(pick.getName());
            if (playerScore == null) {
                playerScore = new PlayerScore(pick.getName(), 0, 0);
                playerScores.put(pick.getName(), playerScore);
            }
            // A tie game's winner is stored as "TIE", so no pick can match it. A pick on a
            // tie counts as wrong and resets the streak.
            boolean correctPick = pick.getPick().equals(game.getWinner());
            playerScore.addTotal();
            if (correctPick) {
                playerScore.addCorrect();
                playerScore.addPoints(pick.getConfidence());
            }
            playerScore.recordStreak(correctPick);
        }
        ArrayList<PlayerScore> standings = new ArrayList<>(playerScores.values());
        // Points come first because confidence is the point of the game. Accuracy and then correct picks break ties.
        standings.sort((a, b) -> {
            int pointComparison = Integer.compare(b.getPoints(), a.getPoints());
            if (pointComparison != 0) {
                return pointComparison;
            }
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
            System.out.printf("%d. %-10s %3d pts  %d/%d (%.1f%%) [Current Streak: %d] [Longest Streak: %d]%n", rank, playerScore.getName(), playerScore.getPoints(),playerScore.getCorrect(), playerScore.getTotal(), playerScore.getPercentage(), playerScore.getCurrentStreak(), playerScore.getLongestStreak());
            rank++;
        }
    }
}
