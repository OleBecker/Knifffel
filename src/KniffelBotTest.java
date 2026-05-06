import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class KniffelBotTest {
    public static void main(String[] args) {
        Spieler bot1 = new Spieler("Bot 1");
        Spieler bot2 = new Spieler("Bot 2");
        Tabelle tabelle1 = new Tabelle(bot1.getName());
        Tabelle tabelle2 = new Tabelle(bot2.getName());

        int anzahlWuerfel = 10;
        int seiten = 10;
        Random random = new Random();

        while (!tabelle1.istVoll() || !tabelle2.istVoll()) {
            for (Spieler bot : new Spieler[]{bot1, bot2}) {
                Tabelle tabelle = bot == bot1 ? tabelle1 : tabelle2;
                if (tabelle.istVoll()) continue;

                System.out.println("\n" + bot.getName() + " ist am Zug!");
                Becher becher = new Becher(anzahlWuerfel, seiten);
                boolean[] behalten = new boolean[anzahlWuerfel];

                // Drei Würfe, zufällige Auswahl der zu behaltenden Würfel
                for (int wurfNummer = 1; wurfNummer <= 3; wurfNummer++) {
                    becher.werfen(behalten);
                    int[] augen = becher.getAugen();
                    System.out.print("Wurf " + wurfNummer + ": ");
                    for (int wert : augen) System.out.print(wert + " ");
                    System.out.println();

                    if (wurfNummer == 3) break;
                    // Zufällig entscheiden, welche Würfel behalten werden
                    for (int i = 0; i < behalten.length; i++) {
                        behalten[i] = random.nextBoolean();
                    }
                }

                int[] augen = becher.getAugen();
                System.out.println("Endgültiger Wurf: " + Arrays.toString(augen));

                // Beste freie Kategorie mit Punkten > 0 suchen
                List<String> freieKategorien = tabelle.getFreieKategorien();
                String besteKategorie = null;
                int maxPunkte = -1;
                for (String kat : freieKategorien) {
                    int punkte = KniffelAuswertung.berechnePunkte(augen, kat);
                    if (punkte > maxPunkte && punkte > 0) {
                        maxPunkte = punkte;
                        besteKategorie = kat;
                    }
                }
                // Falls keine Kategorie mit Punkten > 0, nimm irgendeine freie Kategorie
                if (besteKategorie == null) {
                    besteKategorie = freieKategorien.get(0);
                    maxPunkte = KniffelAuswertung.berechnePunkte(augen, besteKategorie);
                }

                System.out.println("Bot trägt in Kategorie '" + besteKategorie + "' ein. Punkte: " + maxPunkte);

                tabelle.tragePunkteEin(besteKategorie, maxPunkte);
                tabelle.druckeTabelle();
            }
        }

        // Endstand
        System.out.println("\n--- Endstand ---");
        tabelle1.druckeTabelle();
        tabelle2.druckeTabelle();

        int p1 = tabelle1.getGesamtPunkte();
        int p2 = tabelle2.getGesamtPunkte();
        if (p1 > p2) System.out.println("Bot 1 gewinnt!");
        else if (p2 > p1) System.out.println("Bot 2 gewinnt!");
        else System.out.println("Unentschieden!");
    }

    }
