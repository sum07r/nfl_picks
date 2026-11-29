public class PlayerScore {

    private String name;
    private int correct;
    private int total;
    private int points;
    private int currentStreak;
    private int longestStreak;

    public PlayerScore(String name, int correct, int total) {
        this.name = name;
        this.correct = correct;
        this.total = total;
        this.points = 0;
        this.currentStreak = 0;
        this.longestStreak = 0;
    }

    public String getName() {
        return name;
    }

    public int getCorrect() {
        return correct;
    }

    public int getTotal() {
        return total;
    }

    public void addCorrect() {
        this.correct++;
    }

    public void addTotal() {
        this.total++;
    }

    // division is done in decimals. 
    // Returns 0 when there are no scored picks to avoid dividing by zero.
    public double getPercentage() {
        if (total == 0) {
            return 0.0;
        }

        return 100.0 * (correct / (double) total);
    }

    public int getPoints() {
        return points;
    }

    public void addPoints(int points) {
        this.points += points;
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    // Streaks follow the order picks were entered in
    // A wrong pick resets the current streak but never lowers the longest one.
    public void recordStreak(boolean correct) {
        if (correct) {
            this.currentStreak++;
            if (this.currentStreak > this.longestStreak) {
                this.longestStreak = this.currentStreak;
            }
        } else {
            this.currentStreak = 0;
        }
    }

    public int getLongestStreak() {
        return longestStreak;
    }

}
