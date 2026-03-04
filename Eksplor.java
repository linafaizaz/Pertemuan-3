import javax.swing.JFileChooser;
import java.io.*;

public class Eksplor {
    public static void main(String[] args) {
        JFileChooser pilih = new JFileChooser();
        int status = pilih.showOpenDialog(null);

        if (status == JFileChooser.APPROVE_OPTION) {
            File fileTarget = pilih.getSelectedFile();
            try {
                FileInputStream masuk = new FileInputStream(fileTarget);
                int data;
                while ((data = masuk.read()) != -1) {
                    System.out.print((char) data);
                }
                masuk.close();
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
