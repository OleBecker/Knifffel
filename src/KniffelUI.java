import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class KniffelUI extends JFrame {
    private final int anzahlWuerfel = 10;
    private final int seiten = 10;
    private final Becher becher = new Becher(anzahlWuerfel, seiten);
    private final Tabelle tabelle = new Tabelle("Spieler");
    private final JCheckBox[] wuerfelCheck = new JCheckBox[anzahlWuerfel];
    private final JLabel[] wuerfelLabel = new JLabel[anzahlWuerfel];
    private final JComboBox<String> kategorieBox;
    private final JButton wuerfelnButton = new JButton("Würfeln");
    private final JButton eintragenButton = new JButton("Eintragen");
    private int wurfNummer = 1;

    public KniffelUI() {
        setTitle("Kniffel");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Würfelanzeige
        JPanel wuerfelPanel = new JPanel(new GridLayout(2, anzahlWuerfel));
        for (int i = 0; i < anzahlWuerfel; i++) {
            wuerfelLabel[i] = new JLabel("?", SwingConstants.CENTER);
            wuerfelLabel[i].setFont(new Font("Arial", Font.BOLD, 24));
            wuerfelPanel.add(wuerfelLabel[i]);
        }
        for (int i = 0; i < anzahlWuerfel; i++) {
            wuerfelCheck[i] = new JCheckBox("Behalten");
            wuerfelPanel.add(wuerfelCheck[i]);
        }
        add(wuerfelPanel, BorderLayout.NORTH);

        // Kategorieauswahl
        kategorieBox = new JComboBox<>(tabelle.getFreieKategorien().toArray(new String[0]));
        JPanel controlPanel = new JPanel();
        controlPanel.add(wuerfelnButton);
        controlPanel.add(new JLabel("Kategorie:"));
        controlPanel.add(kategorieBox);
        controlPanel.add(eintragenButton);
        add(controlPanel, BorderLayout.CENTER);

        // Tabelle
        JTextArea tabelleArea = new JTextArea(12, 30);
        tabelleArea.setEditable(false);
        add(new JScrollPane(tabelleArea), BorderLayout.SOUTH);

        // Würfeln-Button
        wuerfelnButton.addActionListener(e -> {
            boolean[] behalten = new boolean[anzahlWuerfel];
            for (int i = 0; i < anzahlWuerfel; i++) {
                behalten[i] = wuerfelCheck[i].isSelected();
            }
            becher.werfen(behalten);
            int[] augen = becher.getAugen();
            for (int i = 0; i < anzahlWuerfel; i++) {
                wuerfelLabel[i].setText(String.valueOf(augen[i]));
            }
            wurfNummer++;
            if (wurfNummer > 3) wuerfelnButton.setEnabled(false);
        });

        // Eintragen-Button
        eintragenButton.addActionListener(e -> {
            int[] augen = becher.getAugen();
            String kategorie = (String) kategorieBox.getSelectedItem();
            int punkte = KniffelAuswertung.berechnePunkte(augen, kategorie);
            tabelle.tragePunkteEin(kategorie, punkte);
            tabelleArea.setText("");
            tabelle.druckeTabelle(tabelleArea);
            // Reset für nächste Runde
            for (JCheckBox cb : wuerfelCheck) cb.setSelected(false);
            for (JLabel lbl : wuerfelLabel) lbl.setText("?");
            wurfNummer = 1;
            wuerfelnButton.setEnabled(true);
            // Kategorienliste aktualisieren
            kategorieBox.removeAllItems();
            for (String kat : tabelle.getFreieKategorien()) kategorieBox.addItem(kat);
            if (tabelle.istVoll()) {
                JOptionPane.showMessageDialog(this, "Spiel beendet! Gesamtpunkte: " + tabelle.getGesamtPunkte());
                wuerfelnButton.setEnabled(false);
                eintragenButton.setEnabled(false);
            }
        });

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Hilfsmethode für die Tabelle-Ausgabe
    public static void main(String[] args) {
        SwingUtilities.invokeLater(KniffelUI::new);
    }
}
