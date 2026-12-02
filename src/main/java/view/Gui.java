
package view;

import javax.swing.*;

public class Gui {

    private JButton gomb;
    private JLabel cimke;
    private int szam;
    private JFrame ablak;

    public Gui() {
        formazas();
    }

    void formazas() {

        ablak = new JFrame("Első Swing alkalmazás");

        JPanel panel = new JPanel();

        panel.add(cimke);
        panel.add(gomb);

        ablak.add(panel);

        ablak.setSize(400, 300);
        ablak.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ablak.setLocationRelativeTo(null);
        szam = 0;
        gomb.addActionListener(e -> {
            szam++;;
            cimke.setText(String.valueOf(szam));
        });

        ablak.setVisible(true);
    }
}
