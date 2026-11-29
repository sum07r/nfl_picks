public class Picks {

    private String name;
    private String gameId;
    private String pick;
    private int confidence;

    public Picks(String name, String gameId, String pick, int confidence) {
        this.name = name;
        this.gameId = gameId;
        this.pick = pick;
        this.confidence = confidence;
    }

    public String getName() {
        return name;
    }

    public String getGameId() {
        return gameId;
    }

    public String getPick() {
        return pick;
    }

    public int getConfidence() {
        return confidence;
    }

    public String toCsv() {
        return name + "," + gameId + "," + pick + "," + confidence;
    }



}
