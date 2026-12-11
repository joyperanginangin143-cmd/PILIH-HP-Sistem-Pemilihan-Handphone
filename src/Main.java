import model.*;
import basisdata.*;
import layanan.*;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        Handphone hp1 = new Handphone("XM-02", "Redmi 13C", 6, 128, "MediaTek Helio G85", 
                    48, "IPS LCD", 90, 5000, 8, "50 MP AI", 50, 18, 1499000);
        Handphone hp2 = new Handphone("XM-01", "Redmi A3", 4, 128, "MediaTek Helio G36",
                    35, "IPS LCD", 90, 5000, 5, "8 MP AI", 35, 10, 1199000);
        Handphone hp3 = new Handphone("XM-05", "Redmi 14C", 6, 128, "MediaTek Helio G81-Ultra", 
                    50, "IPS LCD", 120, 5160, 13, "50 MP AI", 52, 18, 1599000);
        
        System.out.println("Handphone 1: " + hp1);
        System.out.println("Handphone 2: " + hp2);
        System.out.println("Handphone 3: " + hp3);
      
        // Contoh kebutuhan
        System.out.println("Kebutuhan: " + Kebutuhan.GAMING + ", " + Kebutuhan.FOTOGRAFI_KONTEN + ", " + Kebutuhan.HARIAN);
        
        // Mengoneksikan netbeans ke database
        System.out.println("Koneksi MySQL " + (KoneksiDB.getInstance().ujiKoneksi() ? " Terhubung " : " Gagal " ));
        HandphoneDAO dao = DAOFactory.buatHandphoneDAO(DAOFactory.Sumber.MYSQL);
        System.out.println("Handphone yang tersedia adalah " + dao.semua().size());   
        
        
        // Memanggil handphone yang mendekati harga Rp1.500.000
        HandphoneDAO dao1 = DAOFactory.buatHandphoneDAO(DAOFactory.Sumber.MYSQL);
        LayananSPK spk = new LayananSPK();
        List<Handphone> hasil = spk.rekomendasi(dao1.semua(), Kebutuhan.HARIAN, 1500000L);
        System.out.println("Harga Handphone yang mendekati Rp 1.500.000: " + hasil.get(0));
    }
}
