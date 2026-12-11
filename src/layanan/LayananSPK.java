package layanan;

import aturan.*;
import java.util.*;
import model.*;

public class LayananSPK {

    public StrategiRekomendasi pilihStrategi(Kebutuhan kebutuhan) {
        return switch (kebutuhan) {
            case GAMING -> new StrategiGaming();
            case FOTOGRAFI_KONTEN -> new StrategiFotografiKonten();
            case HARIAN -> new StrategiKebutuhanHarian();
        };
    }

    public List<Handphone> rekomendasi(List<Handphone> semuaHp, Kebutuhan kebutuhan, long budgetMaks) {
        StrategiRekomendasi strategi = pilihStrategi(kebutuhan);
        List<Handphone> cocok = new ArrayList<>();
        for (Handphone hp : semuaHp) {
            if (hp.getHarga() <= budgetMaks) cocok.add(hp);
        }
        cocok.sort(Comparator.comparingDouble(strategi::hitungSkor).reversed());
        return cocok;
    }

    public List<String> daftarKebutuhanTercover(Handphone hp) {
        List<String> cover = new ArrayList<>();
        if (hp.getSkorProsesor() >= 70 && hp.getRamGb() >= 8) {
            cover.add("Gaming (performa & multitasking lancar)");
        }
        if (hp.getSkorKamera() >= 72 && hp.getJenisLayar().toUpperCase().contains("AMOLED")) {
            cover.add("Fotografi & Pembuatan Konten (kamera tajam & layar akurat)");
        }
        if (hp.getBateraiMah() >= 4500 && hp.getStorageGb() >= 128) {
            cover.add("Kebutuhan Dasar Harian (chat, belajar, kantoran, sosmed)");
        }
        if (cover.isEmpty()) cover.add("Kebutuhan Dasar Ringan (komunikasi & browsing)");
        return cover;
    }

    public String analisisIndividu(Handphone utama, Handphone pembanding) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(utama.getNamaHp()).append(" (").append(utama.getHargaRupiah()).append(") ===\n\n");
        sb.append(" Kelebihan : \n");
        if (utama.getHarga() < pembanding.getHarga())
            sb.append("- Harga lebih hemat Rp ").append(String.format("%,d", pembanding.getHarga() - utama.getHarga())).append(".\n");
        if (utama.getSkorProsesor() > pembanding.getSkorProsesor())
            sb.append("- Prosesor lebih bertenaga (").append(utama.getProsesor()).append(").\n");
        if (utama.getRamGb() > pembanding.getRamGb() || utama.getStorageGb() > pembanding.getStorageGb())
            sb.append("- Memori yang ringan (").append(utama.getStorageRamTeks()).append(").\n");
        if (utama.getSkorKamera() > pembanding.getSkorKamera())
            sb.append("- Kamera belakang lebih unggul (").append(utama.getKameraBelakang()).append(").\n");
        if (utama.getKameraDepanMp() > pembanding.getKameraDepanMp())
            sb.append("- Kamera depan lebih besar (").append(utama.getKameraDepanMp()).append(" MP).\n");
        if (utama.getBateraiMah() > pembanding.getBateraiMah())
            sb.append("- Baterai lebih besar (").append(utama.getBateraiMah()).append(" mAh).\n");
        if (utama.getFastChargingW() > pembanding.getFastChargingW())
            sb.append("- Fast charging lebih cepat (").append(utama.getFastChargingW()).append(" W).\n");
        if (utama.getRefreshRate() > pembanding.getRefreshRate())
            sb.append("- Layar lebih mulus (").append(utama.getRefreshRate()).append(" Hz).\n");

        sb.append("\n Kekurangan : \n");
        boolean adaKurang = false;
        if (utama.getHarga() > pembanding.getHarga()) {
            sb.append("- Harga lebih mahal Rp ").append(String.format("%,d", utama.getHarga() - pembanding.getHarga())).append(".\n");
            adaKurang = true;
        }
        if (utama.getSkorProsesor() < pembanding.getSkorProsesor()) {
            sb.append("- Performa prosesor di bawah ").append(pembanding.getNamaHp()).append(".\n");
            adaKurang = true;
        }
        if (utama.getSkorKamera() < pembanding.getSkorKamera()) {
            sb.append("- Kamera kalah dari ").append(pembanding.getKameraBelakang()).append(".\n");
            adaKurang = true;
        }
        if (utama.getFastChargingW() < pembanding.getFastChargingW()) {
            sb.append("- Pengisian daya lebih pelan (").append(utama.getFastChargingW()).append(" W vs ").append(pembanding.getFastChargingW()).append(" W).\n");
            adaKurang = true;
        }
        if (!adaKurang) sb.append("- Tidak ada kekurangan signifikan dibanding lawannya.\n");

        sb.append("\n Kebutuhan yang bisa dicover : \n");
        for (String k : daftarKebutuhanTercover(utama)) sb.append("• ").append(k).append("\n");
        return sb.toString();
    }
}