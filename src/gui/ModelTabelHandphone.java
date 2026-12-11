package gui;

import java.util.*;
import javax.swing.table.AbstractTableModel;
import model.Handphone;

public class ModelTabelHandphone extends AbstractTableModel {
    private static final String[] JUDUL = {
        "Nama HP", "Storage / RAM", "Prosesor", "Layar & Refresh Rate",
        "Baterai", "Kamera Depan", "Kamera Belakang", "Fast Charging", "Harga"
    };
    private List<Handphone> data = new ArrayList<>();

    public void muat(List<Handphone> baru) {
        this.data = new ArrayList<>(baru);
        fireTableDataChanged();
    }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return JUDUL.length; }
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
            default -> "";
        };
    }
}