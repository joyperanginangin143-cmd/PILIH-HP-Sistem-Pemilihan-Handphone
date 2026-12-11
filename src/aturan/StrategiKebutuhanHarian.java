package aturan;

import model.Handphone;

public class StrategiKebutuhanHarian implements StrategiRekomendasi {
    @Override
    public double hitungSkor(Handphone hp) {
        double skorBaterai = Math.min(hp.getBateraiMah() / 5160.0 * 100.0, 100.0);
        double skorStorage = Math.min(hp.getStorageGb() / 256.0 * 100.0, 100.0);
        double skorCas = Math.min(hp.getFastChargingW() / 67.0 * 100.0, 100.0);
        return (skorBaterai * 0.35) + (hp.getSkorProsesor() * 0.25) + (skorStorage * 0.20) + (skorCas * 0.20);
    }
    @Override public String namaStrategi() { return "Kebutuhan Dasar Harian"; }
}