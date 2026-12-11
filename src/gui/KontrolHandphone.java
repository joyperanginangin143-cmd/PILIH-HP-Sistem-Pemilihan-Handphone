package gui;

import basisdata.HandphoneDAO;
import eksepsi.KesalahanBasisDataException;
import java.util.*;
import layanan.LayananSPK;
import model.*;

public class KontrolHandphone {
    private final HandphoneDAO dao;
    private final LayananSPK spk = new LayananSPK();
    private List<Handphone> semuaHp = new ArrayList<>();

    public KontrolHandphone(HandphoneDAO dao) { this.dao = dao; }
    public void muatDariDatabase() throws KesalahanBasisDataException { this.semuaHp = dao.semua(); }
    public List<Handphone> daftarSemua() { return new ArrayList<>(semuaHp); }

    public List<Handphone> cari(String kata) throws KesalahanBasisDataException {
        if (kata == null || kata.isBlank()) return daftarSemua();
        return dao.cari(kata.trim());
    }

    public LayananSPK getSpk() { return spk; }
}