package basisdata;

import java.sql.*;

public class KoneksiDB {
    private static KoneksiDB instance;
    private final String url = "jdbc:mysql://localhost:3306/pilih_hp?serverTimezone=Asia/Jakarta";
    private final String username = "root";
    private final String password = "";
    private Connection koneksi;

    private KoneksiDB() { }

    public static synchronized KoneksiDB getInstance() {
        if (instance == null) instance = new KoneksiDB();
        return instance;
    }

    public Connection getKoneksi() throws SQLException {
        if (koneksi == null || koneksi.isClosed()) {
            koneksi = DriverManager.getConnection(url, username, password);
        }
        return koneksi;
    }

    public boolean ujiKoneksi() {
        try { return getKoneksi() != null && !getKoneksi().isClosed(); }
        catch (SQLException e) { return false; }
    }
}