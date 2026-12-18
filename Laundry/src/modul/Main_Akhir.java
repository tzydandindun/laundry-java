import javax.swing.SwingUtilities;
import modul.FormLaundry_Akhir;

public class Main_Akhir {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new FormLaundry_Akhir().setVisible(true);
            }
        });
    }
}