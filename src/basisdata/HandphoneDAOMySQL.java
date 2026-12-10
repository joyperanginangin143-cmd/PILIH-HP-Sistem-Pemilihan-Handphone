package basisdata;

import eksepsi.KesalahanBasisDataException;
import java.sql.*;
import java.util.*;
import model.Handphone;

public class HandphoneDAOMySQL implements HandphoneDAO {
    private Connection koneksi() throws SQLException {
        return KoneksiDB.getInstance().getKoneksi();
    }

    private Handphone bentukHandphone(ResultSet rs) throws SQLException {
        return new Handphone(
            rs.getString("kode_hp"), rs.getString("nama_hp"),
            rs.getInt("ram_gb"), rs.getInt("storage_gb"),
            rs.getString("prosesor"), rs.getInt("skor_prosesor"),
            rs.getString("jenis_layar"), rs.getInt("refresh_rate"),
            rs.getInt("baterai_mah"), rs.getInt("kamera_depan_mp"),
            rs.getString("kamera_belakang"), rs.getInt("skor_kamera"),
            rs.getInt("fast_charging_w"), rs.getLong("harga")
        );
    }

    @Override
    public List<Handphone> semua() throws KesalahanBasisDataException {
        String sql = "SELECT * FROM handphone ORDER BY harga ASC";
        List<Handphone> hasil = new ArrayList<>();
        try (PreparedStatement ps = koneksi().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) hasil.add(bentukHandphone(rs));
        } catch (SQLException e) {
            throw new KesalahanBasisDataException("Gagal memuat data HP dari MySQL", e);
        }
        return hasil;
    }

    @Override
    public List<Handphone> cari(String kataKunci) throws KesalahanBasisDataException {
        String sql = "SELECT * FROM handphone WHERE LOWER(nama_hp) LIKE ? OR LOWER(prosesor) LIKE ? ORDER BY harga ASC";
        List<Handphone> hasil = new ArrayList<>();
        String pola = "%" + kataKunci.toLowerCase() + "%";
        try (PreparedStatement ps = koneksi().prepareStatement(sql)) {
            ps.setString(1, pola); ps.setString(2, pola);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) hasil.add(bentukHandphone(rs));
            }
        } catch (SQLException e) {
            throw new KesalahanBasisDataException("Gagal mencari data HP", e);
        }
        return hasil;
    }
}