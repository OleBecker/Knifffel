import java.util.Scanner;

public class Spieler {
    private final String name;
    private final Scanner scanner = new Scanner(System.in);

    public Spieler(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean[] frageBehalten(int anzahlWuerfel) {
        boolean[] behalten = new boolean[anzahlWuerfel];
        System.out.println(name + ", welche Würfel möchtest du behalten? Gib die Positionen (1-" + anzahlWuerfel + ") durch Leerzeichen getrennt ein, oder drücke Enter für keinen:");
        String input = scanner.nextLine().trim();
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
        return behalten;
    }

    // Statische Methode, um einen Spieler mit Namenseingabe zu erzeugen
    public static Spieler erstelleMitNamen() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Bitte gib deinen Namen ein: ");
        String name = sc.nextLine().trim();
        return new Spieler(name);
    }
}