package gui;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import model.*;

public class DialogPilihHp extends JDialog {
    private final KontrolHandphone kontrol;
    private final JComboBox<Kebutuhan> pilihKebutuhan = new JComboBox<>(Kebutuhan.values());
    private final JTextField isiBudget = new JTextField("4000000", 14);
    private final JComboBox<Handphone> comboHasilHp = new JComboBox<>();
    private final JTextArea areaRingkasan = new JTextArea(8, 42);
    private List<Handphone> hasilFilter;

    public DialogPilihHp(JFrame induk, KontrolHandphone kontrol) {
        super(induk, "Pilih HP Sesuai Kebutuhan & Budget", true);
        this.kontrol = kontrol;
        susunTampilan();
        pack();
        setLocationRelativeTo(induk);
    }

    private void susunTampilan() {
        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(14, 14, 10, 14));
        form.add(new JLabel("Kebutuhan Utama:")); form.add(pilihKebutuhan);
        form.add(new JLabel("Budget Maksimal (Rp):")); form.add(isiBudget);
        form.add(new JLabel("Pilih Handphone:")); form.add(comboHasilHp);

        areaRingkasan.setEditable(false);
        areaRingkasan.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        comboHasilHp.addActionListener(e -> tampilkanRingkasan());

        JButton btnCari = new JButton("Cari Rekomendasi");
        btnCari.addActionListener(e -> prosesCari());
        JButton btnTerapkan = new JButton("Tampilkan di Tabel Utama");
        btnTerapkan.addActionListener(e -> dispose());
        JButton btnTutup = new JButton("Batal");
        btnTutup.addActionListener(e -> { hasilFilter = null; dispose(); });

        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bawah.add(btnCari); bawah.add(btnTerapkan); bawah.add(btnTutup);

        setLayout(new BorderLayout(8, 8));
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(areaRingkasan), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
    }

    private void prosesCari() {
        try {
            long budget = Long.parseLong(isiBudget.getText().replaceAll("[^0-9]", ""));
            Kebutuhan keb = (Kebutuhan) pilihKebutuhan.getSelectedItem();
            hasilFilter = kontrol.pilihRekomendasi(keb, budget);
            comboHasilHp.removeAllItems();
            if (hasilFilter.isEmpty()) {
                areaRingkasan.setText("Tidak ada HP Xiaomi di bawah Rp " + budget);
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
            "Skor Kecocokan (" + keb.getLabel() + "): " + String.format("%.1f / 100", skor) + "\n" +
            "Prosesor: " + hp.getProsesor() + " | RAM/Storage: " + hp.getStorageRamTeks() + "\n" +
            "Layar: " + hp.getJenisLayar() + " " + hp.getRefreshRate() + " Hz | Baterai: " + hp.getBateraiMah() + " mAh (" + hp.getFastChargingW() + " W)\n" +
            "Kamera: Belakang " + hp.getKameraBelakang() + ", Depan " + hp.getKameraDepanMp() + " MP"
        );
    }

    public List<Handphone> getHasilFilter() { return hasilFilter; }
}