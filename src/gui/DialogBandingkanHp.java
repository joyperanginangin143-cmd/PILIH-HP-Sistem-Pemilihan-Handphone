package gui;

import java.awt.*;
import javax.swing.*;
import model.Handphone;

public class DialogBandingkanHp extends JDialog {
    private final KontrolHandphone kontrol;
    private final JComboBox<Handphone> comboHp1 = new JComboBox<>();
    private final JComboBox<Handphone> comboHp2 = new JComboBox<>();
    private final JTextArea areaHasil1 = new JTextArea(16, 34);
    private final JTextArea areaHasil2 = new JTextArea(16, 34);

    public DialogBandingkanHp(JFrame induk, KontrolHandphone kontrol) {
        super(induk, "Bandingkan 2 Handphone Xiaomi", true);
        this.kontrol = kontrol;
        for (Handphone hp : kontrol.daftarSemua()) {
            comboHp1.addItem(hp);
            comboHp2.addItem(hp);
        }
        if (comboHp2.getItemCount() > 1) comboHp2.setSelectedIndex(1);
        susunTampilan();
        pack();
        setLocationRelativeTo(induk);
    }

    private void susunTampilan() {
        JPanel atas = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnBanding = new JButton("Bandingkan");
        btnBanding.addActionListener(e -> prosesBandingkan());
        atas.add(new JLabel("HP 1:")); atas.add(comboHp1);
        atas.add(new JLabel("VS  HP 2:")); atas.add(comboHp2);
        atas.add(btnBanding);

        areaHasil1.setEditable(false); areaHasil2.setEditable(false);
        areaHasil1.setLineWrap(true); areaHasil2.setLineWrap(true);
        areaHasil1.setWrapStyleWord(true); areaHasil2.setWrapStyleWord(true);

        JPanel tengah = new JPanel(new GridLayout(1, 2, 12, 0));
        tengah.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        tengah.add(new JScrollPane(areaHasil1));
        tengah.add(new JScrollPane(areaHasil2));

        JButton btnTutup = new JButton("Tutup");
        btnTutup.addActionListener(e -> dispose());
        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bawah.add(btnTutup);

        setLayout(new BorderLayout());
        add(atas, BorderLayout.NORTH);
        add(tengah, BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
        prosesBandingkan();
    }

    private void prosesBandingkan() {
        Handphone hp1 = (Handphone) comboHp1.getSelectedItem();
        Handphone hp2 = (Handphone) comboHp2.getSelectedItem();
        if (hp1 == null || hp2 == null) return;
        if (hp1.getKodeHp().equals(hp2.getKodeHp())) {
            areaHasil1.setText("Pilih dua handphone yang berbeda.");
            areaHasil2.setText("");
            return;
        }
        areaHasil1.setText(kontrol.getSpk().analisisIndividu(hp1, hp2));
        areaHasil2.setText(kontrol.getSpk().analisisIndividu(hp2, hp1));
    }
}