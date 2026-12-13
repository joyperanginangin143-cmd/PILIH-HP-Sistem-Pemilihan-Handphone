package gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import model.Handphone;

public class DialogBandingkanHp extends JDialog {
    private final KontrolHandphone kontrol;
    private final JComboBox<Handphone> comboHp1 = new JComboBox<>();
    private final JComboBox<Handphone> comboHp2 = new JComboBox<>();
    private final JTextArea areaHasil1 = new JTextArea(16, 34);
    private final JTextArea areaHasil2 = new JTextArea(16, 34);

    private static final Color WARNA_HEADER = new Color(30, 41, 59);
    private static final Color WARNA_AKSEN = new Color(255, 105, 0);
    private static final Color WARNA_LATAR = new Color(241, 245, 249);
    private static final Color WARNA_GARIS = new Color(226, 232, 240);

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
        setLayout(new BorderLayout());
        getContentPane().setBackground(WARNA_LATAR);

        // Header + Panel Pemilih HP
        JPanel banner = new JPanel(new BorderLayout());
        banner.setBackground(WARNA_HEADER);
        banner.setBorder(new EmptyBorder(12, 18, 12, 18));
        JLabel judul = new JLabel("Perbandingan Spesifikasi Head-to-Head");
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("Segoe UI", Font.BOLD, 15));
        banner.add(judul, BorderLayout.WEST);

        JPanel pemilih = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 12));
        pemilih.setBackground(Color.WHITE);
        pemilih.setBorder(new MatteBorder(0, 0, 1, 0, WARNA_GARIS));

        comboHp1.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        comboHp2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JLabel lblVs = new JLabel("VS");
        lblVs.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblVs.setForeground(WARNA_AKSEN);

        JButton btnBanding = buatTombol("Bandingkan", WARNA_AKSEN);
        btnBanding.addActionListener(e -> prosesBandingkan());

        pemilih.add(new JLabel("HP 1:"));
        pemilih.add(comboHp1);
        pemilih.add(lblVs);
        pemilih.add(new JLabel("HP 2:"));
        pemilih.add(comboHp2);
        pemilih.add(btnBanding);

        JPanel atas = new JPanel(new BorderLayout());
        atas.add(banner, BorderLayout.NORTH);
        atas.add(pemilih, BorderLayout.SOUTH);

        // Dua Kartu Hasil Perbandingan
        siapkanArea(areaHasil1);
        siapkanArea(areaHasil2);

        JPanel tengah = new JPanel(new GridLayout(1, 2, 14, 0));
        tengah.setBackground(WARNA_LATAR);
        tengah.setBorder(new EmptyBorder(14, 18, 14, 18));
        tengah.add(bungkusKartu(areaHasil1, " Analisis HP 1 "));
        tengah.add(bungkusKartu(areaHasil2, " Analisis HP 2 "));

        // Footer Tombol Tutup
        JButton btnTutup = buatTombol("Tutup", new Color(100, 116, 139));
        btnTutup.addActionListener(e -> dispose());
        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 10));
        bawah.setBackground(Color.WHITE);
        bawah.setBorder(new MatteBorder(1, 0, 0, 0, WARNA_GARIS));
        bawah.add(btnTutup);

        add(atas, BorderLayout.NORTH);
        add(tengah, BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
        prosesBandingkan();
    }

    private void siapkanArea(JTextArea area) {
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        area.setBackground(new Color(248, 250, 252));
        area.setBorder(new EmptyBorder(10, 12, 10, 12));
    }

    private JScrollPane bungkusKartu(JTextArea area, String judulKartu) {
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBackground(Color.WHITE);
        scroll.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(WARNA_GARIS, 1),
                judulKartu,
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12), WARNA_HEADER
        ));
        return scroll;
    }

    private JButton buatTombol(String teks, Color warna) {
        JButton btn = new JButton(teks);
        btn.setBackground(warna);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorder(new EmptyBorder(8, 16, 8, 16));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setBackground(warna.darker()); }
            @Override public void mouseExited(MouseEvent e) { btn.setBackground(warna); }
        });
        return btn;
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