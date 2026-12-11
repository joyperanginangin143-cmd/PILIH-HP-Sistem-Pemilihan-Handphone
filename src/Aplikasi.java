import basisdata.*;
import gui.*;
import javax.swing.*;

public class Aplikasi {
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); }
        catch (Exception e) { System.err.println("Tema gagal dimuat."); }

        SwingUtilities.invokeLater(() -> {
            HandphoneDAO dao = DAOFactory.buatHandphoneDAO(DAOFactory.Sumber.MYSQL);
            new JendelaUtama(new KontrolHandphone(dao)).setVisible(true);
        });
    }
}