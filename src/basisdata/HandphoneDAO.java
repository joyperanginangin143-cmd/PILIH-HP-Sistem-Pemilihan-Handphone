package basisdata;

import eksepsi.KesalahanBasisDataException;
import java.util.List;
import model.Handphone;

public interface HandphoneDAO {
    List<Handphone> semua() throws KesalahanBasisDataException;
    List<Handphone> cari(String kataKunci) throws KesalahanBasisDataException;
}