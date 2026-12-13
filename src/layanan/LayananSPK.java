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

    private String keteranganKebutuhan(Kebutuhan k) {
        return switch (k) {
            case GAMING -> "Gaming (performa & multitasking lancar)";
            case FOTOGRAFI_KONTEN -> "Fotografi & Pembuatan Konten (kamera tajam & layar akurat)";
            case HARIAN -> "Kebutuhan Dasar Harian (chat, belajar, kantoran, sosmed)";
        };
    }

    public List<String> daftarKebutuhanTercover(Handphone hp) {
        List<Kebutuhan> tercover = new ArrayList<>();

        if (hp.getSkorProsesor() >= 70 && hp.getRamGb() >= 8) {
            tercover.add(Kebutuhan.GAMING);
        }
        if (hp.getSkorKamera() >= 72 && hp.getJenisLayar().toUpperCase().contains("AMOLED")) {
            tercover.add(Kebutuhan.FOTOGRAFI_KONTEN);
        }
        if (hp.getBateraiMah() >= 4500 && hp.getStorageGb() >= 128) {
            tercover.add(Kebutuhan.HARIAN);
        }

        List<String> hasil = new ArrayList<>();
        if (tercover.isEmpty()) {
            double skor = pilihStrategi(Kebutuhan.HARIAN).hitungSkor(hp);
            hasil.add("Kebutuhan Dasar Ringan (komunikasi & browsing) — Skor: " + String.format("%.1f / 100", skor));
            return hasil;
        }

        // Urutkan kebutuhan yang dicover dari skor tertinggi ke terendah
        tercover.sort((a, b) -> Double.compare(
                pilihStrategi(b).hitungSkor(hp),
                pilihStrategi(a).hitungSkor(hp)
        ));

        for (Kebutuhan k : tercover) {
            double skor = pilihStrategi(k).hitungSkor(hp);
            hasil.add(keteranganKebutuhan(k) + " — Skor: " + String.format("%.1f / 100", skor));
        }
        return hasil;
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

        List<String> kebutuhanTercover = daftarKebutuhanTercover(utama);
        sb.append("\nSkor Kecocokan Tertinggi : ")
          .append(kebutuhanTercover.get(0)).append("\n");

        sb.append("\nKebutuhan yang bisa dicover :\n");
        for (String k : kebutuhanTercover) {
            sb.append("• ").append(k).append("\n");
        }
        return sb.toString();
    }
}