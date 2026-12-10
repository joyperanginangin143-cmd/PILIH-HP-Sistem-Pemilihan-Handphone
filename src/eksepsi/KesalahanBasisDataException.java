package eksepsi;

public class KesalahanBasisDataException extends PilihHpException {
    public KesalahanBasisDataException(String pesan, Throwable sebab) { super(pesan, sebab); }
}