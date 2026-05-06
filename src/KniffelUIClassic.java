import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class KniffelUIClassic extends JFrame {
    private final int anzahlWuerfel = 5;
    private final int seiten = 6;
    private final Becher becher = new Becher(anzahlWuerfel, seiten);
    private final Tabelle tabelle = new Tabelle("Spieler");
    private final JCheckBox[] wuerfelCheck = new JCheckBox[anzahlWuerfel];
    private final JLabel[] wuerfelLabel = new JLabel[anzahlWuerfel];
    private final JComboBox<String> kategorieBox;
    private final JButton wuerfelnButton = new JButton("Würfeln");
    private final JButton eintragenButton = new JButton("Eintragen");
    private int wurfNummer = 1;

    // Unicode-Würfelsymbole für 1-6
    private static final String[] WUERFEL_UNICODE = {
            "\u2680", "\u2681", "\u2682", "\u2683", "\u2684", "\u2685"
    };

    // JTable für die Punkttabelle
    private final DefaultTableModel tableModel;
    private final JTable scoreTable;

    public KniffelUIClassic() {
        setTitle("Klassisches Kniffel");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Würfelanzeige
        JPanel wuerfelPanel = new JPanel(new GridLayout(2, anzahlWuerfel));
        for (int i = 0; i < anzahlWuerfel; i++) {
            wuerfelLabel[i] = new JLabel("?", SwingConstants.CENTER);
            wuerfelLabel[i].setFont(new Font("Arial", Font.BOLD, 48));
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

        // JTable für die Punkttabelle
        String[] kategorien = tabelle.getAlleKategorien();
        tableModel = new DefaultTableModel(new Object[]{"Kategorie", "Punkte"}, 0);
        for (String kat : kategorien) {
            tableModel.addRow(new Object[]{kat, ""});
        }
        scoreTable = new JTable(tableModel);
        scoreTable.setEnabled(false);
        add(new JScrollPane(scoreTable), BorderLayout.SOUTH);

        // Würfeln-Button
        wuerfelnButton.addActionListener(e -> {
            boolean[] behalten = new boolean[anzahlWuerfel];
            for (int i = 0; i < anzahlWuerfel; i++) {
                behalten[i] = wuerfelCheck[i].isSelected();
            }
            becher.werfen(behalten);
            int[] augen = becher.getAugen();
            for (int i = 0; i < anzahlWuerfel; i++) {
                int w = augen[i];
                if (w >= 1 && w <= 6) {
                    wuerfelLabel[i].setText(WUERFEL_UNICODE[w - 1]);
                } else {
                    wuerfelLabel[i].setText(String.valueOf(w));
                }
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
            updateScoreTable();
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

    private void updateScoreTable() {
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String kat = (String) tableModel.getValueAt(i, 0);
            Integer punkte = tabelle.getPunkte(kat);
            tableModel.setValueAt(punkte == null ? "" : punkte, i, 1);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(KniffelUIClassic::new);
    }
}
