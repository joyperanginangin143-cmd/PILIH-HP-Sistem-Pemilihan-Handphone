package model;

import java.text.NumberFormat;
import java.util.Locale;

public class Handphone {
    private final String kodeHp, namaHp, prosesor, jenisLayar, kameraBelakang;
    private final int ramGb, storageGb, skorProsesor, refreshRate, bateraiMah, kameraDepanMp, skorKamera, fastChargingW;
    private final long harga;

    public Handphone(String kodeHp, String namaHp, int ramGb, int storageGb,
                     String prosesor, int skorProsesor, String jenisLayar,
                     int refreshRate, int bateraiMah, int kameraDepanMp,
                     String kameraBelakang, int skorKamera, int fastChargingW, long harga) {
        this.kodeHp = kodeHp; this.namaHp = namaHp; this.ramGb = ramGb; this.storageGb = storageGb;
        this.prosesor = prosesor; this.skorProsesor = skorProsesor; this.jenisLayar = jenisLayar;
        this.refreshRate = refreshRate; this.bateraiMah = bateraiMah; this.kameraDepanMp = kameraDepanMp;
        this.kameraBelakang = kameraBelakang; this.skorKamera = skorKamera;
        this.fastChargingW = fastChargingW; this.harga = harga;
    }

    public String getKodeHp() { return kodeHp; }
    public String getNamaHp() { return namaHp; }
    public int getRamGb() { return ramGb; }
    public int getStorageGb() { return storageGb; }
    public String getStorageRamTeks() { return ramGb + " GB / " + storageGb + " GB"; }
    public String getProsesor() { return prosesor; }
    public int getSkorProsesor() { return skorProsesor; }
    public String getJenisLayar() { return jenisLayar; }
    public int getRefreshRate() { return refreshRate; }
    public int getBateraiMah() { return bateraiMah; }
    public int getKameraDepanMp() { return kameraDepanMp; }
    public String getKameraBelakang() { return kameraBelakang; }
    public int getSkorKamera() { return skorKamera; }
    public int getFastChargingW() { return fastChargingW; }
    public long getHarga() { return harga; }

    public String getHargaRupiah() {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        nf.setMaximumFractionDigits(0);
        return nf.format(harga);
    }

    @Override public String toString() { return namaHp + " (" + getHargaRupiah() + ")"; }
}