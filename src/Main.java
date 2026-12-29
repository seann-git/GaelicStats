public class Main {

    public static void main(String[] args) {

        // Create player object
        Player player1 = new Player(1, "Seann Greene", "Wing Half Back", 5);

        // Display player information
        System.out.println("--- Player Information ---");
        System.out.println("Player ID: " + player1.getPlayerId());
        System.out.println("Name: " + player1.getName());
        System.out.println("Position: " + player1.getPosition());
        System.out.println("Squad Number: " + player1.getSquadNumber());

        // Update player position
        player1.setPosition("Midfield");

        // Display updated position
        System.out.println("Updated Position: " + player1.getPosition());
    }
}