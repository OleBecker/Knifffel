import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Optional für die UI-Ausgabe
import javax.swing.JTextArea;

public class Tabelle {
    private final String spielerName;
    private final Map<String, Integer> eintraege;

    public Tabelle(String spielerName) {
        this.spielerName = spielerName;
        this.eintraege = new LinkedHashMap<>();
        // Kategorien für zehnseitige Würfel
        eintraege.put("Einer", null);
        eintraege.put("Zweier", null);
        eintraege.put("Dreier", null);
        eintraege.put("Vierer", null);
        eintraege.put("Fünfer", null);
        eintraege.put("Sechser", null);
        eintraege.put("Siebener", null);
        eintraege.put("Achter", null);
        eintraege.put("Neuner", null);
        eintraege.put("Zehner", null);
        eintraege.put("Dreierpasch", null);
        eintraege.put("Viererpasch", null);
        eintraege.put("Full House", null);
        eintraege.put("Kleine Straße", null);
        eintraege.put("Große Straße", null);
        eintraege.put("Riesige Straße", null);
        eintraege.put("Kniffel", null);
        eintraege.put("Chance", null);
        // Spezialkategorien für deine Variante
        eintraege.put("Full Villa", null);
        eintraege.put("Superkniffel", null);
        eintraege.put("Autobahn", null);
    }

    public void tragePunkteEin(String kategorie, int punkte) {
        if (!eintraege.containsKey(kategorie)) {
            System.out.println("Kategorie existiert nicht!");
            return;
        }
        if (eintraege.get(kategorie) != null) {
            System.out.println("Kategorie wurde schon ausgefüllt!");
            return;
        }
        eintraege.put(kategorie, punkte);
    }

    public Integer getPunkte(String kategorie) {
        return eintraege.get(kategorie);
    }

    public int getGesamtPunkte() {
        int summe = 0;
        for (Integer punkte : eintraege.values()) {
            if (punkte != null) summe += punkte;
        }
        return summe;
    }

    public void druckeTabelle() {
        System.out.println("Punkttabelle für " + spielerName + ":");
        for (Map.Entry<String, Integer> entry : eintraege.entrySet()) {
            String punkteStr = entry.getValue() == null ? "-" : entry.getValue().toString();
            System.out.printf("%-18s: %s\n", entry.getKey(), punkteStr);
        }
        System.out.println("Gesamtpunkte: " + getGesamtPunkte());
    }

    public boolean istVoll() {
        for (Integer punkte : eintraege.values()) {
            if (punkte == null) return false;
        }
        return true;
    }

    // Gibt alle noch offenen Kategorien als String zurück
    public String getKategorienListe() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : eintraege.entrySet()) {
            if (entry.getValue() == null) {
                sb.append(entry.getKey()).append(", ");
            }
        }
        if (sb.length() > 2) sb.setLength(sb.length() - 2); // letztes Komma entfernen
        return sb.toString();
    }

    // Gibt alle noch offenen Kategorien als Liste zurück (für Bots/Automatisierung)
    public List<String> getFreieKategorien() {
        List<String> frei = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : eintraege.entrySet()) {
            if (entry.getValue() == null) frei.add(entry.getKey());
        }
        return frei;
    }

    // Optional: Für die Swing-UI
    public void druckeTabelle(JTextArea area) {
        area.append("Punkttabelle für " + spielerName + ":\n");
        for (Map.Entry<String, Integer> entry : eintraege.entrySet()) {
            String punkteStr = entry.getValue() == null ? "-" : entry.getValue().toString();
            area.append(String.format("%-18s: %s\n", entry.getKey(), punkteStr));
        }
        area.append("Gesamtpunkte: " + getGesamtPunkte() + "\n");
    }
    public String[] getAlleKategorien() {
        return eintraege.keySet().toArray(new String[0]);
    }
}
