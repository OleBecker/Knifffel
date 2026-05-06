public class Becher {
    private final Wuerfel[] wuerfel;
    private final int[] augen;

    public Becher(int anzahl, int seiten) {
        wuerfel = new Wuerfel[anzahl];
        augen = new int[anzahl];
        for (int i = 0; i < anzahl; i++) {
            wuerfel[i] = new Wuerfel(seiten);
        }
    }

    public void werfen(boolean[] behalten) {
        for (int i = 0; i < wuerfel.length; i++) {
            if (behalten == null || !behalten[i]) {
                augen[i] = wuerfel[i].werfen();
            }
        }
    }

    public int[] getAugen() {
        return augen.clone();
    }
}
