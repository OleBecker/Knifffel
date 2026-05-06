import java.util.Arrays;
import java.util.Scanner;

public class KniffelGemischt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int anzahlWuerfel = 10;
        int[] wuerfe = new int[anzahlWuerfel];
        int[] seiten = new int[anzahlWuerfel];
        // Die ersten 5 Würfel sind 12-seitig, die letzten 5 sind 6-seitig
        for (int i = 0; i < 5; i++) seiten[i] = 12;
        for (int i = 5; i < 10; i++) seiten[i] = 6;
        boolean[] behalten = new boolean[anzahlWuerfel];
        int wurfNummer = 1;

        while (wurfNummer <= 3) {
            for (int i = 0; i < anzahlWuerfel; i++) {
                if (!behalten[i]) {
                    wuerfe[i] = (int)(Math.random() * seiten[i]) + 1;
                }
            }
            System.out.print("Wurf " + wurfNummer + ": ");
            for (int i = 0; i < anzahlWuerfel; i++) {
                System.out.print(wuerfe[i] + " ");
            }
            System.out.println();

            if (wurfNummer == 3) break;

            System.out.println("Welche Würfel möchtest du behalten? Gib die Positionen (1-10) durch Leerzeichen getrennt ein, oder drücke Enter für keinen:");
            String input = scanner.nextLine().trim();
            Arrays.fill(behalten, false);
            if (!input.isEmpty()) {
                String[] tokens = input.split("\\s+");
                for (String token : tokens) {
                    try {
                        int pos = Integer.parseInt(token) - 1;
                        if (pos >= 0 && pos < anzahlWuerfel) {
                            behalten[pos] = true;
                        }
                    } catch (NumberFormatException e) {
                        // ignorieren
                    }
                }
            }
            wurfNummer++;
        }

        // Auswertung: Zähle alle Werte von 1 bis 12
        int[] counts = new int[12];
        for (int wurf : wuerfe) {
            counts[wurf - 1]++;
        }
        // Klassische Kniffel-Auswertung
        boolean kniffel = false, viererpasch = false, dreierpasch = false, fullHouse = false, kleineStrasse = false, grosseStrasse = false, fullVilla = false;
        int paare = 0;
        for (int c : counts) {
            if (c == 5 || c == 10) kniffel = true; // 5 gleiche (Kniffel), 10 gleiche (Superkniffel)
            if (c >= 4) viererpasch = true;
            if (c >= 3) dreierpasch = true;
            if (c == 2) paare++;
        }
        if (dreierpasch && paare >= 1) fullHouse = true;
        // Spezialauswertung wie in Main.java
        boolean superkniffel = false, neunerpasch = false, achterpasch = false, siebenerpasch = false, sechserpasch = false, autobahn = false, riesigeStrasse = false;
        for (int c : counts) {
            if (c == 10) superkniffel = true;
            if (c == 9) neunerpasch = true;
            if (c == 8) achterpasch = true;
            if (c == 7) siebenerpasch = true;
            if (c == 6) sechserpasch = true;
        }
        if (sechserpasch && viererpasch) fullVilla = true;
        // Straße: längste Sequenz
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
        if (maxSeq >= 5) grosseStrasse = true;

        System.out.println("Endgültiger Wurf: " + Arrays.toString(wuerfe));
        System.out.println("Häufigkeiten der Augenzahlen (1-12):");
        for (int i = 0; i < counts.length; i++) {
            System.out.printf("%2d: %d\n", i+1, counts[i]);
        }
        System.out.println("Ergebnis:");
        if (superkniffel) System.out.println("Superkniffel!");
        else if (neunerpasch) System.out.println("Neunerpasch!");
        else if (achterpasch) System.out.println("Achterpasch!");
        else if (siebenerpasch) System.out.println("Siebenerpasch!");
        else if (sechserpasch) System.out.println("Sechserpasch!");
        else if (fullVilla) System.out.println("Full Villa!");
        else if (autobahn) System.out.println("Autobahn!");
        else if (riesigeStrasse) System.out.println("Riesige Straße!");
        else if (kniffel) System.out.println("Kniffel!");
        else if (grosseStrasse) System.out.println("Große Straße!");
        else if (kleineStrasse) System.out.println("Kleine Straße!");
        else if (fullHouse) System.out.println("Full House!");
        else if (viererpasch) System.out.println("Viererpasch!");
        else if (dreierpasch) System.out.println("Dreierpasch!");
        else System.out.println("Chance: " + Arrays.stream(wuerfe).sum());
    }
}
