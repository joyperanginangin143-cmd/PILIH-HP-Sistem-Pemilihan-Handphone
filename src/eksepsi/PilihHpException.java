package eksepsi;

public class PilihHpException extends Exception {
    public PilihHpException(String pesan) { super(pesan); }
    public PilihHpException(String pesan, Throwable sebab) { super(pesan, sebab); }
}