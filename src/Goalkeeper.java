public class Goalkeeper extends Player {
    private int saves;

    public Goalkeeper(String name, int saves) {
        super(name);
        this.saves = saves;
    }

    public int getSaves() {
        return saves;
    }
}
