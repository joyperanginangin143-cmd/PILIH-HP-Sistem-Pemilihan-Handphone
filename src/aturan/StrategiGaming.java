package aturan;

import model.Handphone;

public class StrategiGaming implements StrategiRekomendasi {
    @Override
    public double hitungSkor(Handphone hp) {
        double skorRam = Math.min(hp.getRamGb() / 16.0 * 100.0, 100.0);
        double skorHz = (hp.getRefreshRate() >= 120) ? 100.0 : (hp.getRefreshRate() >= 90 ? 70.0 : 40.0);
        double skorCas = Math.min(hp.getFastChargingW() / 120.0 * 100.0, 100.0);
        return (hp.getSkorProsesor() * 0.50) + (skorRam * 0.20) + (skorHz * 0.15) + (skorCas * 0.15);
    }
    @Override public String namaStrategi() { return "Gaming"; }
}