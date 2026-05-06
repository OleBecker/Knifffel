import java.util.Arrays;
import java.util.Scanner;

public class KniffelSpiel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Zwei Spieler mit Namenseingabe und eigener Tabelle
        Spieler spieler1 = Spieler.erstelleMitNamen();
        Spieler spieler2 = Spieler.erstelleMitNamen();
        Tabelle tabelle1 = new Tabelle(spieler1.getName());
        Tabelle tabelle2 = new Tabelle(spieler2.getName());

        int anzahlWuerfel = 10;
        int seiten = 10;

        // Solange mindestens eine Tabelle nicht voll ist, weiterspielen
        while (!tabelle1.istVoll() || !tabelle2.istVoll()) {
            for (Spieler spieler : new Spieler[]{spieler1, spieler2}) {
                Tabelle tabelle = spieler == spieler1 ? tabelle1 : tabelle2;
                if (tabelle.istVoll()) continue; // Spieler überspringen, wenn Tabelle voll

                System.out.println("\n" + spieler.getName() + " ist am Zug!");
                Becher becher = new Becher(anzahlWuerfel, seiten);
                boolean[] behalten = new boolean[anzahlWuerfel];

                for (int wurfNummer = 1; wurfNummer <= 3; wurfNummer++) {
                    becher.werfen(behalten);
                    int[] augen = becher.getAugen();
                    System.out.print("Wurf " + wurfNummer + ": ");
                    for (int wert : augen) System.out.print(wert + " ");
                    System.out.println();

                    if (wurfNummer == 3) break;
                    behalten = spieler.frageBehalten(anzahlWuerfel);
                }

                int[] augen = becher.getAugen();
                System.out.println("Endgültiger Wurf: " + Arrays.toString(augen));

                // Punkte und Kategorie bestimmen
                System.out.println("Mögliche Kategorien: " + tabelle.getKategorienListe());
                System.out.print("In welche Kategorie möchtest du eintragen? ");
                String kategorie = scanner.nextLine().trim();
                int punkte = KniffelAuswertung.berechnePunkte(augen, kategorie);
                if (punkte == 0) {
                    System.out.println("Das Ergebnis passt nicht zur gewählten Kategorie! Es werden 0 Punkte eingetragen.");
                }
                tabelle.tragePunkteEin(kategorie, punkte);
            }

            // Am Ende beide Tabellen ausgeben
            System.out.println("\n--- Endstand ---");
            tabelle1.druckeTabelle();
            tabelle2.druckeTabelle();
        }
    }
}
