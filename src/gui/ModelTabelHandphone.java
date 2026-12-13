package gui;

import java.util.*;
import javax.swing.table.AbstractTableModel;
import layanan.LayananSPK;
import model.Handphone;
import model.Kebutuhan;

public class ModelTabelHandphone extends AbstractTableModel {
    private static final String[] JUDUL = {
        "Nama HP", "Storage / RAM", "Prosesor", "Layar & Refresh Rate",
        "Baterai", "Kamera Depan", "Kamera Belakang", "Fast Charging",
        "Harga", "Skor Kecocokan"
    };

    private List<Handphone> data = new ArrayList<>();
    private Kebutuhan kebutuhanAktif = null;
    private final LayananSPK spk = new LayananSPK();

    public void muat(List<Handphone> baru) {
        boolean strukturBerubah = (this.kebutuhanAktif != null);
        this.data = new ArrayList<>(baru);
        this.kebutuhanAktif = null;
        if (strukturBerubah) {
            fireTableStructureChanged();
        } else {
            fireTableDataChanged();
        }
    }

    public void muatDenganSkor(List<Handphone> baru, Kebutuhan kebutuhan) {
        boolean strukturBerubah = (this.kebutuhanAktif == null);
        this.data = new ArrayList<>(baru);
        this.kebutuhanAktif = kebutuhan;
        if (strukturBerubah) {
            fireTableStructureChanged();
        } else {
            fireTableDataChanged();
        }
    }

    @Override public int getRowCount() { return data.size(); }

    @Override
    public int getColumnCount() {
        return (kebutuhanAktif == null) ? JUDUL.length - 1 : JUDUL.length;
    }

    @Override public String getColumnName(int kolom) { return JUDUL[kolom]; }
    
    
    @Override
    public Object getValueAt(int baris, int kolom) {
        Handphone hp = data.get(baris);
        return switch (kolom) {
            case 0 -> hp.getNamaHp();
            case 1 -> hp.getStorageRamTeks();
            case 2 -> hp.getProsesor();
            case 3 -> hp.getJenisLayar() + " " + hp.getRefreshRate() + " Hz";
            case 4 -> hp.getBateraiMah() + " mAh";
            case 5 -> hp.getKameraDepanMp() + " MP";
            case 6 -> hp.getKameraBelakang();
            case 7 -> hp.getFastChargingW() + " W";
            case 8 -> hp.getHargaRupiah();
            case 9 -> {
                if (kebutuhanAktif == null) yield "-";
                double skor = spk.pilihStrategi(kebutuhanAktif).hitungSkor(hp);
                yield String.format("%.1f / 100", skor);
            }
            default -> "";
        };
    }
}