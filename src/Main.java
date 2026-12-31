public class Main {
    public static void main(String[] args) {

        // Inheritance
        Goalkeeper goalkeeper = new Goalkeeper("Courtois", 7);
        System.out.println("Goalkeeper: " + goalkeeper.getName());
        System.out.println("Saves: " + goalkeeper.getSaves());

        // Composition
        Match elClasico = new Match(3, 1);
        System.out.println("Match score:");
        elClasico.showScore();

        // Aggregation
        Player midfielder = new Player("Bellingham");
        Team realMadrid = new Team("Real Madrid", midfielder);
        realMadrid.showTeam();
    }
}