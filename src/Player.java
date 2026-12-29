public class Player {

    private int playerId;
    private String name;
    private String position;
    private int squadNumber;

    // Constructor
    public Player(int playerId, String name,
            String position, int squadNumber) {

        this.playerId = playerId;
        this.name = name;
        this.position = position;
        this.squadNumber = squadNumber;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getPlayerId() {
        return playerId;
    }

    public String getPosition() {
        return position;
    }

    public int getSquadNumber() {
        return squadNumber;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setSquadNumber(int squadNumber) {
        this.squadNumber = squadNumber;
    }

}
