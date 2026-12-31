public class Team {
    private String name;
    private Player player;

    public Team(String name, Player player) {
        this.name = name;
        this.player = player;
    }

    public void showTeam() {
        System.out.println(name + ": " + player.getName());
    }
}