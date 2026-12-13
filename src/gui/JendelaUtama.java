package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import model.Handphone;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import model.Kebutuhan;

public class JendelaUtama extends JFrame {
    private final KontrolHandphone kontrol;
    private final ModelTabelHandphone modelTabel = new ModelTabelHandphone();
    private final JTable tabel = new JTable(modelTabel);
    private final JTextField isiCari = new JTextField(22);
    private final JLabel labelStatus = new JLabel(" Memuat data...");

    // Palet warna konsisten (Tema Xiaomi Modern)
    private static final Color WARNA_HEADER = new Color(30, 41, 59);
    private static final Color WARNA_AKSEN = new Color(255, 105, 0);
    private static final Color WARNA_LATAR = new Color(241, 245, 249);
    private static final Color WARNA_GARIS = new Color(226, 232, 240);
    private static final Color WARNA_TEKS_SEKUNDER = new Color(100, 116, 139);

    public JendelaUtama(KontrolHandphone kontrol) {
        super("PILIH-HP | Sistem Pendukung Keputusan memilih Handphone Xiaomi");
        this.kontrol = kontrol;
        susunTampilan();
        muatDataAwal();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 650);
        setMinimumSize(new Dimension(960, 520));
        setLocationRelativeTo(null);
    }

    private void susunTampilan() {
        setLayout(new BorderLayout());
        getContentPane().setBackground(WARNA_LATAR);

        // 1. Banner Header dengan Ikon Vektor (Graphics2D)
        JPanel banner = new JPanel(new BorderLayout(16, 0));
        banner.setBackground(WARNA_HEADER);
        banner.setBorder(BorderFactory.createEmptyBorder(16, 22, 16, 22));

        JPanel ikonHp = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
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

        JPanel teksBanner = new JPanel(new GridLayout(2, 1, 0, 3));
        teksBanner.setOpaque(false);
        JLabel judul = new JLabel("PILIH-HP : Sistem Pendukung Keputusan memilih Handphone Xiaomi");
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("Segoe UI", Font.BOLD, 19));

        JLabel subJudul = new JLabel("Daftar Spesifikasi Lengkap mengenai Handphone merk Xiaomi  ");
        subJudul.setForeground(new Color(203, 213, 225));
        subJudul.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        teksBanner.add(judul);
        teksBanner.add(subJudul);
        banner.add(ikonHp, BorderLayout.WEST);
        banner.add(teksBanner, BorderLayout.CENTER);

        // 2. Toolbar Pencarian & Aksi (Card Putih)
        JPanel panelKontrol = new JPanel(new BorderLayout());
        panelKontrol.setBackground(Color.WHITE);
        panelKontrol.setBorder(new CompoundBorder(
                new MatteBorder(0, 0, 1, 0, WARNA_GARIS),
                new EmptyBorder(12, 20, 12, 20)
        ));

        JPanel kiriCari = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        kiriCari.setOpaque(false);
        JLabel lblCari = new JLabel("Cari HP:");
        lblCari.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblCari.setForeground(WARNA_HEADER);

        isiCari.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        isiCari.setBorder(new CompoundBorder(
                new LineBorder(new Color(203, 213, 225), 1, true),
                new EmptyBorder(6, 10, 6, 10)
        ));

        JButton tombolCari = buatTombol("Cari", new Color(51, 65, 85));
        tombolCari.setEnabled(false);
        isiCari.getDocument().addDocumentListener(new DocumentListener() {
            private void cekIsi() {
                tombolCari.setEnabled(!isiCari.getText().trim().isEmpty());
            }
            @Override public void insertUpdate(DocumentEvent e) { cekIsi(); }
            @Override public void removeUpdate(DocumentEvent e) { cekIsi(); }
            @Override public void changedUpdate(DocumentEvent e) { cekIsi(); }
        });
        JButton tombolReset = buatTombol("Tampilkan Semua", new Color(100, 116, 139));
        kiriCari.add(lblCari);
        kiriCari.add(isiCari);
        kiriCari.add(tombolCari);
        kiriCari.add(tombolReset);

        JPanel kananAksi = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        kananAksi.setOpaque(false);
        JButton tombolPilih = buatTombol("Pilih HP Sesuai Budget", WARNA_AKSEN);
        JButton tombolBandingkan = buatTombol("Bandingkan 2 Handphone", new Color(14, 116, 144));
        kananAksi.add(tombolPilih);
        kananAksi.add(tombolBandingkan);

        panelKontrol.add(kiriCari, BorderLayout.WEST);
        panelKontrol.add(kananAksi, BorderLayout.EAST);

        tombolCari.addActionListener(e -> aksiCari());
        isiCari.addActionListener(e -> aksiCari());
        tombolReset.addActionListener(e -> {
            isiCari.setText("");
            modelTabel.muat(kontrol.daftarSemua());
            aturLebarKolom();
            labelStatus.setText("Total Handphone Xiaomi yang tersedia: " + kontrol.daftarSemua().size() + " unit");
        });
        tombolPilih.addActionListener(e -> aksiPilihHP());
        tombolBandingkan.addActionListener(e -> aksiBandingkanHp());

        JPanel atas = new JPanel(new BorderLayout());
        atas.add(banner, BorderLayout.NORTH);
        atas.add(panelKontrol, BorderLayout.SOUTH);

        // 3. Pengaturan Tabel Modern
        aturTampilanTabel();
        JScrollPane gulirTabel = new JScrollPane(tabel);
        gulirTabel.setBorder(new LineBorder(WARNA_GARIS, 1));
        gulirTabel.getViewport().setBackground(Color.WHITE);

        labelStatus.setFont(new Font("Segoe UI", Font.BOLD, 12));
        labelStatus.setForeground(WARNA_HEADER);
        labelStatus.setBorder(new EmptyBorder(0, 2, 8, 2));

        JPanel pembungkusTabel = new JPanel(new BorderLayout());
        pembungkusTabel.setBackground(WARNA_LATAR);
        pembungkusTabel.setBorder(new EmptyBorder(12, 20, 16, 20));
        pembungkusTabel.add(labelStatus, BorderLayout.NORTH);
        pembungkusTabel.add(gulirTabel, BorderLayout.CENTER);

        add(atas, BorderLayout.NORTH);
        add(pembungkusTabel, BorderLayout.CENTER);
    }

    private void aturTampilanTabel() {
        tabel.setRowHeight(34);
        tabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabel.setShowVerticalLines(false);
        tabel.setGridColor(WARNA_GARIS);
        tabel.setSelectionBackground(new Color(255, 237, 213));
        tabel.setSelectionForeground(new Color(154, 52, 18));
        tabel.setIntercellSpacing(new Dimension(0, 1));

        JTableHeader header = tabel.getTableHeader();
        header.setBackground(WARNA_HEADER);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(0, 38));
        header.setReorderingAllowed(false);

        // Renderer sel dengan padding & perataan kolom
        tabel.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                JLabel comp = (JLabel) super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                comp.setBorder(new EmptyBorder(0, 10, 0, 10));
                if (!sel) {
                    comp.setBackground(r % 2 == 0 ? Color.WHITE : new Color(248, 250, 252));
                    comp.setForeground(new Color(15, 23, 42));
                }
                else if (c == 8) {
                    comp.setHorizontalAlignment(SwingConstants.RIGHT);
                    comp.setFont(comp.getFont().deriveFont(Font.BOLD));
                } else if (c == 4 || c == 5 || c == 7 || c == 9) {
                    comp.setHorizontalAlignment(SwingConstants.CENTER);
                } else {
                    comp.setHorizontalAlignment(SwingConstants.LEFT);
                }
                return comp;
            }
        });
        
        aturLebarKolom();
    }

    
    private void aturLebarKolom() {
        int[] lebar = {160, 110, 155, 140, 80, 90, 150, 90, 105, 115};
        for (int i = 0; i < lebar.length && i < tabel.getColumnModel().getColumnCount(); i++) {
            tabel.getColumnModel().getColumn(i).setPreferredWidth(lebar[i]);
        }
    }
    
    
    private JButton buatTombol(String teks, Color warna) {
        JButton btn = new JButton(teks);
        btn.setBackground(warna);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorder(new EmptyBorder(8, 16, 8, 16));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Efek hover sederhana saat mouse menyentuh tombol
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setBackground(warna.darker()); }
            @Override public void mouseExited(MouseEvent e) { btn.setBackground(warna); }
        });
        return btn;
    }

    private void muatDataAwal() {
        new SwingWorker<List<Handphone>, Void>() {
            @Override
            protected List<Handphone> doInBackground() throws Exception {
                kontrol.muatDariDatabase();
                return kontrol.daftarSemua();
            }

            @Override
            protected void done() {
                try {
                    List<Handphone> hasil = get();
                    modelTabel.muat(hasil);
                    aturLebarKolom();
                    labelStatus.setText("Total Handphone Xiaomi yang tersedia: " + hasil.size() + " unit");
                } catch (Exception e) {
                    labelStatus.setText("Gagal memuat database: " + e.getMessage());
                }
            }
        }.execute();
    }

    private void aksiCari() {
        String kata = isiCari.getText().trim();
        if(kata.isEmpty()) {return;}
        try {
            List<Handphone> hasil = kontrol.cari(isiCari.getText());
            modelTabel.muat(hasil);
            aturLebarKolom();
            labelStatus.setText("Menampilkan " + hasil.size() + " hasil pencarian untuk " + kata);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void aksiPilihHP() {
        DialogPilihHp dialog = new DialogPilihHp(this, kontrol);
        dialog.setVisible(true);
        if (dialog.getHasilFilter() != null) {
            Kebutuhan keb = dialog.getKebutuhanTerpilih();
            modelTabel.muatDenganSkor(dialog.getHasilFilter(), keb);
            aturLebarKolom();
            labelStatus.setText("Menampilkan " + dialog.getHasilFilter().size() +
                    " rekomendasi Handphone sesuai kebutuhan " + keb.getLabel().toLowerCase() + " & budget.");
        }
    }

    private void aksiBandingkanHp() {
        new DialogBandingkanHp(this, kontrol).setVisible(true);
    }
}