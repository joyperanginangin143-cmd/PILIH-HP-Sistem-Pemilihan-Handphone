package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import model.*;

public class DialogPilihHp extends JDialog {
    private final KontrolHandphone kontrol;
    private final JComboBox<Kebutuhan> pilihKebutuhan = new JComboBox<>(Kebutuhan.values());
    private final JTextField isiBudget = new JTextField("4000000", 14);
    private final JComboBox<Handphone> comboHasilHp = new JComboBox<>();
    private final JTextArea areaRingkasan = new JTextArea(8, 42);
    private List<Handphone> hasilFilter;

    private static final Color WARNA_HEADER = new Color(30, 41, 59);
    private static final Color WARNA_AKSEN = new Color(255, 105, 0);
    private static final Color WARNA_LATAR = new Color(241, 245, 249);
    private static final Color WARNA_GARIS = new Color(226, 232, 240);

    public DialogPilihHp(JFrame induk, KontrolHandphone kontrol) {
        super(induk, "Pilih HP Sesuai Kebutuhan & Budget yang dimiliki", true);
        this.kontrol = kontrol;
        susunTampilan();
        pack();
        setResizable(false);
        setLocationRelativeTo(induk);
    }

    private void susunTampilan() {
        setLayout(new BorderLayout());
        getContentPane().setBackground(WARNA_LATAR);

        // Header Mini Seragam dengan Jendela Utama
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(WARNA_HEADER);
        header.setBorder(new EmptyBorder(12, 18, 12, 18));
        JLabel judul = new JLabel("Cari Rekomendasi Smartphone");
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("Segoe UI", Font.BOLD, 15));
        header.add(judul, BorderLayout.WEST);

        // Panel Form Input
        JPanel form = new JPanel(new GridLayout(0, 2, 12, 10));
        form.setBackground(Color.WHITE);
        form.setBorder(new CompoundBorder(
                new LineBorder(WARNA_GARIS, 1, true),
                new EmptyBorder(14, 16, 14, 16)
        ));

        Font fontLabel = new Font("Segoe UI", Font.BOLD, 12);
        Font fontInput = new Font("Segoe UI", Font.PLAIN, 13);
        pilihKebutuhan.setFont(fontInput);
        comboHasilHp.setFont(fontInput);
        isiBudget.setFont(fontInput);
        isiBudget.setBorder(new CompoundBorder(
                new LineBorder(new Color(203, 213, 225), 1, true),
                new EmptyBorder(5, 8, 5, 8)
        ));

        JLabel l1 = new JLabel("Kebutuhan Utama:"); l1.setFont(fontLabel);
        JLabel l2 = new JLabel("Budget Maksimal (Rp):"); l2.setFont(fontLabel);
        JLabel l3 = new JLabel("Pilihan Handphone:"); l3.setFont(fontLabel);
        form.add(l1); form.add(pilihKebutuhan);
        form.add(l2); form.add(isiBudget);
        form.add(l3); form.add(comboHasilHp);

        // Area Ringkasan
        areaRingkasan.setEditable(false);
        areaRingkasan.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        areaRingkasan.setBackground(new Color(248, 250, 252));
        areaRingkasan.setBorder(new EmptyBorder(10, 12, 10, 12));
        areaRingkasan.setText("Klik 'Cari Rekomendasi' untuk melihat skor kecocokan HP.");
        comboHasilHp.addActionListener(e -> tampilkanRingkasan());

        JScrollPane scrollRingkasan = new JScrollPane(areaRingkasan);
        scrollRingkasan.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(WARNA_GARIS, 1),
                " Ringkasan Spesifikasi & Skor ",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12), WARNA_HEADER
        ));
        scrollRingkasan.setBackground(Color.WHITE);

        JPanel kontenTengah = new JPanel(new BorderLayout(0, 12));
        kontenTengah.setBackground(WARNA_LATAR);
        kontenTengah.setBorder(new EmptyBorder(14, 18, 10, 18));
        kontenTengah.add(form, BorderLayout.NORTH);
        kontenTengah.add(scrollRingkasan, BorderLayout.CENTER);

        // Panel Tombol Bawah
        JButton btnCari = buatTombol("Cari Rekomendasi", WARNA_AKSEN);
        JButton btnTerapkan = buatTombol("Tampilkan di Tabel Utama", new Color(14, 116, 144));
        JButton btnTutup = buatTombol("Batal", new Color(100, 116, 139));

        btnCari.addActionListener(e -> prosesCari());
        btnTerapkan.addActionListener(e -> dispose());
        btnTutup.addActionListener(e -> { hasilFilter = null; dispose(); });

        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 12));
        bawah.setBackground(Color.WHITE);
        bawah.setBorder(new MatteBorder(1, 0, 0, 0, WARNA_GARIS));
        bawah.add(btnCari);
        bawah.add(btnTerapkan);
        bawah.add(btnTutup);

        add(header, BorderLayout.NORTH);
        add(kontenTengah, BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
    }

    private JButton buatTombol(String teks, Color warna) {
        JButton btn = new JButton(teks);
        btn.setBackground(warna);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorder(new EmptyBorder(8, 14, 8, 14));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setBackground(warna.darker()); }
            @Override public void mouseExited(MouseEvent e) { btn.setBackground(warna); }
        });
        return btn;
    }

    private void prosesCari() {
        try {
            long budget = Long.parseLong(isiBudget.getText().replaceAll("[^0-9]", ""));
            Kebutuhan keb = (Kebutuhan) pilihKebutuhan.getSelectedItem();
            hasilFilter = kontrol.pilihRekomendasi(keb, budget);
            comboHasilHp.removeAllItems();
            if (hasilFilter.isEmpty()) {
                areaRingkasan.setText("Tidak ada HP Xiaomi di bawah Rp " + String.format("%,d", budget));
                return;
            }
            for (Handphone hp : hasilFilter) comboHasilHp.addItem(hp);
            tampilkanRingkasan();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Masukkan angka budget yang valid!");
        }
    }

    private void tampilkanRingkasan() {
        Handphone hp = (Handphone) comboHasilHp.getSelectedItem();
        if (hp == null) return;
        Kebutuhan keb = (Kebutuhan) pilihKebutuhan.getSelectedItem();
        double skor = kontrol.getSpk().pilihStrategi(keb).hitungSkor(hp);
        areaRingkasan.setText(
                "Pilihan: " + hp.getNamaHp() + " (" + hp.getHargaRupiah() + ")\n" +
                "Skor Kecocokan (" + keb.getLabel() + "): " + String.format("%.1f / 100", skor) + "\n\n" +
                "• Prosesor  : " + hp.getProsesor() + " (" + hp.getStorageRamTeks() + ")\n" +
                "• Layar     : " + hp.getJenisLayar() + " " + hp.getRefreshRate() + " Hz\n" +
                "• Baterai   : " + hp.getBateraiMah() + " mAh (" + hp.getFastChargingW() + " W)\n" +
                "• Kamera    : Belakang " + hp.getKameraBelakang() + " | Depan " + hp.getKameraDepanMp() + " MP"
        );
    }

    public List<Handphone> getHasilFilter() { return hasilFilter; }
    public Kebutuhan getKebutuhanTerpilih() { return (Kebutuhan) pilihKebutuhan.getSelectedItem();}
}