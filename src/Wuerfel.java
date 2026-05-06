public class Wuerfel {
    private final int seiten;

    public Wuerfel(int seiten) {
        this.seiten = seiten;
    }

    public int werfen() {
        return (int)(Math.random() * seiten) + 1;
    }
}
