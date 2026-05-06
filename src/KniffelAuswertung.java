import java.util.Arrays;

public class KniffelAuswertung {
    // ... (deine bisherigen Methoden)

    public static int berechnePunkte(int[] wuerfe) {
        // Beispiel: Punkte für Full House, Full Villa, Kniffel usw.
        int[] counts = new int[10];
        for (int wurf : wuerfe) {
            counts[wurf - 1]++;
        }
        boolean superkniffel = false, neunerpasch = false, achterpasch = false, siebenerpasch = false, sechserpasch = false, fullVilla = false, autobahn = false, riesigeStrasse = false, kniffel = false, viererpasch = false, dreierpasch = false, fullHouse = false, kleineStrasse = false, grosseStrasse = false;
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
        if (sechserpasch && viererpasch) fullVilla = true;
        if (dreierpasch && paare == 1) fullHouse = true;

        int[] unique = Arrays.stream(wuerfe).distinct().sorted().toArray();
        int maxSeq = 1, seq = 1;
        for (int i = 1; i < unique.length; i++) {
            if (unique[i] == unique[i - 1] + 1) {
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

        // Beispielhafte Punktevergabe (wie vorher gezeigt)
        if (superkniffel) return 100;
        if (neunerpasch) return 90;
        if (achterpasch) return 80;
        if (siebenerpasch) return 70;
        if (sechserpasch) return 60;
        if (autobahn) return 60;
        if (riesigeStrasse) return 50;
        if (fullVilla) return 50;
        if (kniffel) return 50;
        if (grosseStrasse) return 40;
        if (kleineStrasse) return 30;
        if (fullHouse) return 25;
        if (viererpasch) return Arrays.stream(wuerfe).sum();
        if (dreierpasch) return Arrays.stream(wuerfe).sum();
        // Chance
        return Arrays.stream(wuerfe).sum();
    }

    public static int berechnePunkte(int[] wuerfe, String kategorie) {
        int[] counts = new int[10];
        for (int wurf : wuerfe) {
            counts[wurf - 1]++;
        }
        Arrays.sort(wuerfe);

        switch (kategorie) {
            case "Einer": case "Zweier": case "Dreier": case "Vierer": case "Fünfer":
            case "Sechser": case "Siebener": case "Achter": case "Neuner": case "Zehner":
                int zahl = 0;
                switch (kategorie) {
                    case "Einer": zahl = 1; break;
                    case "Zweier": zahl = 2; break;
                    case "Dreier": zahl = 3; break;
                    case "Vierer": zahl = 4; break;
                    case "Fünfer": zahl = 5; break;
                    case "Sechser": zahl = 6; break;
                    case "Siebener": zahl = 7; break;
                    case "Achter": zahl = 8; break;
                    case "Neuner": zahl = 9; break;
                    case "Zehner": zahl = 10; break;
                }
                int sum = 0;
                for (int w : wuerfe) if (w == zahl) sum += w;
                return sum;

            case "Dreierpasch":
                for (int c : counts) if (c >= 3) return Arrays.stream(wuerfe).sum();
                return 0;
            case "Viererpasch":
                for (int c : counts) if (c >= 4) return Arrays.stream(wuerfe).sum();
                return 0;
            case "Full House":
                boolean found3 = false, found2 = false;
                for (int c : counts) {
                    if (c == 3) found3 = true;
                    if (c == 2) found2 = true;
                }
                return (found3 && found2) ? 25 : 0;
            case "Kleine Straße":
                // 4 aufeinanderfolgende Zahlen
                for (int i = 1, seq = 1; i < wuerfe.length; i++) {
                    if (wuerfe[i] == wuerfe[i - 1] + 1) seq++;
                    else if (wuerfe[i] != wuerfe[i - 1]) seq = 1;
                    if (seq >= 4) return 30;
                }
                return 0;
            case "Große Straße":
                // 5 aufeinanderfolgende Zahlen
                for (int i = 1, seq = 1; i < wuerfe.length; i++) {
                    if (wuerfe[i] == wuerfe[i - 1] + 1) seq++;
                    else if (wuerfe[i] != wuerfe[i - 1]) seq = 1;
                    if (seq >= 5) return 40;
                }
                return 0;
            case "Riesige Straße":
                // 9 aufeinanderfolgende Zahlen
                for (int i = 1, seq = 1; i < wuerfe.length; i++) {
                    if (wuerfe[i] == wuerfe[i - 1] + 1) seq++;
                    else if (wuerfe[i] != wuerfe[i - 1]) seq = 1;
                    if (seq >= 9) return 50;
                }
                return 0;
            case "Kniffel":
                for (int c : counts) if (c == 5) return 50;
                return 0;
            case "Full Villa":
                boolean found6 = false, found4 = false;
                for (int c : counts) {
                    if (c == 6) found6 = true;
                    if (c == 4) found4 = true;
                }
                return (found6 && found4) ? 50 : 0;
            case "Superkniffel":
                for (int c : counts) if (c == 10) return 100;
                return 0;
            case "Autobahn":
                for (int i = 1, seq = 1; i < wuerfe.length; i++) {
                    if (wuerfe[i] == wuerfe[i - 1] + 1) seq++;
                    else if (wuerfe[i] != wuerfe[i - 1]) seq = 1;
                    if (seq >= 10) return 60;
                }
                return 0;
            case "Chance":
                return Arrays.stream(wuerfe).sum();
            default:
                return 0;
        }
    }
}
