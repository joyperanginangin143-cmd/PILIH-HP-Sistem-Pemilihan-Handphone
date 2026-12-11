package gui;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.*;
import model.Handphone;

public class JendelaUtama extends JFrame {
    private final KontrolHandphone kontrol;
    private final ModelTabelHandphone modelTabel = new ModelTabelHandphone();
    private final JTable tabel = new JTable(modelTabel);
    private final JTextField isiCari = new JTextField(20);
    private final JLabel labelStatus = new JLabel(" Memuat data...");

    private static final Color WARNA_HEADER = new Color(30, 41, 59);
    private static final Color WARNA_AKSEN = new Color(255, 105, 0);

    public JendelaUtama(KontrolHandphone kontrol) {
        super("PILIH-HP | Sistem Pendukung Keputusan Memilih Smartphone Xiaomi");
        this.kontrol = kontrol;
        susunTampilan();
        muatDataAwal();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1180, 620);
        setLocationRelativeTo(null);
    }

    private void susunTampilan() {
        setLayout(new BorderLayout());

        // Banner Menarik dengan Ikon Smartphone Vektor (Graphics2D)
        JPanel banner = new JPanel(new BorderLayout(14, 0));
        banner.setBackground(WARNA_HEADER);
        banner.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JPanel ikonHp = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(WARNA_AKSEN);
                g2.fillRoundRect(4, 2, 28, 42, 8, 8);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(7, 6, 22, 30, 4, 4);
                g2.setColor(WARNA_HEADER);
                g2.fillOval(16, 38, 4, 4);
            }
        };
        ikonHp.setOpaque(false);
        ikonHp.setPreferredSize(new Dimension(36, 46));

        JPanel teksBanner = new JPanel(new GridLayout(2, 1));
        teksBanner.setOpaque(false);
        JLabel judul = new JLabel("PILIH-HP : Sistem Pendukung Keputusan Memilih Smartphone Xiaomi");
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        JLabel subJudul = new JLabel("--Urutan Smartphone Xiaomi yg tersedia--  --Rekomendasi Sesuai Kebutuhan & Budget--  --Bandingkan Spesifikasi--");
        subJudul.setForeground(new Color(203, 213, 225));
        subJudul.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        teksBanner.add(judul);
        teksBanner.add(subJudul);

        banner.add(ikonHp, BorderLayout.WEST);
        banner.add(teksBanner, BorderLayout.CENTER);

        // Panel Kontrol Atas
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelTombol.setBackground(Color.WHITE);
        JButton tombolCari = buatTombol("Cari", new Color(51, 65, 85));
        JButton tombolPilih = buatTombol("Pilih HP", WARNA_AKSEN);
        JButton tombolBandingkan = buatTombol("Bandingkan HP", new Color(14, 116, 144));
        
        tombolCari.addActionListener(e -> aksiCari());
        isiCari.addActionListener(e -> aksiCari());
        tombolPilih.addActionListener(e -> aksiPilihHP());
        tombolBandingkan.addActionListener(e -> aksiBandingkanHp());

        panelTombol.add(new JLabel("Cari HP:"));
        panelTombol.add(isiCari);
        panelTombol.add(tombolCari);
        panelTombol.add(tombolPilih);
        panelTombol.add(tombolBandingkan);

        JPanel atas = new JPanel(new BorderLayout());
        atas.add(banner, BorderLayout.NORTH);
        atas.add(panelTombol, BorderLayout.SOUTH);

        tabel.setRowHeight(28);
        tabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabel.getTableHeader().setBackground(WARNA_HEADER);
        tabel.getTableHeader().setForeground(Color.WHITE);
        tabel.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabel.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                Component comp = super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                if (!sel) comp.setBackground(r % 2 == 0 ? Color.WHITE : new Color(248, 250, 252));
                return comp;
            }
        });

        labelStatus.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(labelStatus, BorderLayout.SOUTH);
    }

    private JButton buatTombol(String teks, Color warna) {
        JButton btn = new JButton(teks);
        btn.setBackground(warna); btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false); btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createEmptyBorder(7, 14, 7, 14));
        return btn;
    }

    private void muatDataAwal() {
        new SwingWorker<List<Handphone>, Void>() {
            @Override protected List<Handphone> doInBackground() throws Exception {
                kontrol.muatDariDatabase();
                return kontrol.daftarSemua();
            }
            @Override protected void done() {
                try {
                    List<Handphone> hasil = get();
                    modelTabel.muat(hasil);
                    labelStatus.setText("Total HP Xiaomi tersedia: " + hasil.size() + " unit");
                } catch (Exception e) { labelStatus.setText("Gagal memuat database: " + e.getMessage()); }
            }
        }.execute();
    }

    private void aksiCari() {
        try {
            List<Handphone> hasil = kontrol.cari(isiCari.getText());
            modelTabel.muat(hasil);
            labelStatus.setText("Menampilkan " + hasil.size() + " hasil pencarian.");
        } catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); }
    }

    private void aksiPilihHP() {
        // Di Commit 4 sementara tampilkan info, lalu diganti DialogPilihHP pada Commit 5
        DialogPilihHp dialog = new DialogPilihHp(this, kontrol);
        dialog.setVisible(true);
        if (dialog.getHasilFilter() != null) {
            modelTabel.muat(dialog.getHasilFilter());
            labelStatus.setText("Menampilkan " + dialog.getHasilFilter().size() + " rekomendasi HP sesuai kebutuhan & budget.");
        }
    }

    private void aksiBandingkanHp() {
        new DialogBandingkanHp(this, kontrol).setVisible(true);
    }
}