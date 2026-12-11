package aturan;

import model.Handphone;

public interface StrategiRekomendasi {
    double hitungSkor(Handphone hp);
    String namaStrategi();
}