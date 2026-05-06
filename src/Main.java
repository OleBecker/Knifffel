import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int anzahlWuerfel = 10;
        int[] wuerfe = new int[anzahlWuerfel];
        for (int i = 0; i < anzahlWuerfel; i++) {
            wuerfe[i] = (int)(Math.random() * 10) + 1;
        }
        System.out.print("Wurf: ");
        for (int wurf : wuerfe) {
            System.out.print(wurf + " ");
        }
        System.out.println();

        int[] counts = new int[6];
        for (int wurf : wuerfe) {
            counts[wurf - 1]++;
        }

        boolean superkniffel = false, neunerpasch = false, achterpasch = false, siebenerpasch = false, sechserpasch = false, fullHouse = false, autobahn = false, riesigeStrasse = false, kniffel = false, viererpasch = false, dreierpasch = false, House = false, kleineStrasse = false, grosseStrasse = false;
        int paare = 0;
        for (int c : counts) {
            if (c == 10) superkniffel = true;
            if (c == 9) neunerpasch = true;
            if (c == 8) achterpasch = true;
            if (c == 7) siebenerpasch = true;
            if (c == 6) sechserpasch = true;
            if (c == 5) kniffel = true;
            if (c == 4) viererpasch = true;
            if (c == 3) dreierpasch = true;
            if (c == 2) paare++;
        }
        if (sechserpasch && viererpasch ) fullHouse = true;
        if (dreierpasch && paare == 1) House = true;

        // Kleine Straße: 4 aufeinanderfolgende Zahlen
        // Große Straße: 5 aufeinanderfolgende Zahlen
        int[] unique = Arrays.stream(wuerfe).distinct().sorted().toArray();
        int maxSeq = 1, seq = 1;
        for (int i = 1; i < unique.length; i++) {
            if (unique[i] == unique[i-1] + 1) {
                seq++;
                if (seq > maxSeq) maxSeq = seq;
            } else {
                seq = 1;
            }
        }
        if (maxSeq >= 10) autobahn = true;
        if (maxSeq >= 9) riesigeStrasse = true;
        if (maxSeq >= 4) kleineStrasse = true;
        if (maxSeq == 5) grosseStrasse = true;

        System.out.println("Ergebnis:");
        if (kniffel) System.out.println("Kniffel!");
        else if (superkniffel) System.out.println("Superkniffel!");
        else if (neunerpasch) System.out.println("Neunerpasch!");
        else if (achterpasch) System.out.println("Achterpasch!");
        else if (siebenerpasch) System.out.println("Siebenerpasch!");
        else if (sechserpasch) System.out.println("Sechserpasch!");
        else if (House) System.out.println("House!");
        else if (autobahn) System.out.println("Autobahn!");
        else if (riesigeStrasse) System.out.println("Riesige Straße!");
        else if (grosseStrasse) System.out.println("Große Straße!");
        else if (kleineStrasse) System.out.println("Kleine Straße!");
        else if (fullHouse) System.out.println("Full House!");
        else if (viererpasch) System.out.println("Viererpasch!");
        else if (dreierpasch) System.out.println("Dreierpasch!");
        else System.out.println("Chance: " + Arrays.stream(wuerfe).sum());
    }
}