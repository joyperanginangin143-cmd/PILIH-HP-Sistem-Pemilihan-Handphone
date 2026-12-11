package aturan;

import model.Handphone;

public class StrategiFotografiKonten implements StrategiRekomendasi {
    @Override
    public double hitungSkor(Handphone hp) {
        double skorSelfie = Math.min(hp.getKameraDepanMp() / 32.0 * 100.0, 100.0);
        double skorStorage = Math.min(hp.getStorageGb() / 512.0 * 100.0, 100.0);
        double skorLayar = hp.getJenisLayar().toUpperCase().contains("AMOLED") ? 100.0 : 55.0;
        return (hp.getSkorKamera() * 0.50) + (skorSelfie * 0.20) + (skorStorage * 0.15) + (skorLayar * 0.15);
    }
    @Override public String namaStrategi() { return "Fotografi & Pembuatan Konten"; }
}