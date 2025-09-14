public class Main {

    public static void escapeDungeon(int room) {
        // Stop-betingelse: udgangen
        if (room == 0) {
            System.out.println("Du har fundet udgangen!");
        } else {
            System.out.println("Du er i rum " + room + " ... går videre.");
            // Rekursivt kald: gå til næste rum
            escapeDungeon(room - 1);
        }
    }

    public static void main(String[] args) {
        escapeDungeon(5); // Start i rum 5
    }
}
