import javax.swing.JOptionPane;
import java.io.*;

public class SalinData {
    public static void main(String[] args) {
        String fileAsal = JOptionPane.showInputDialog("Masukkan nama file sumber:");
        String fileHasil = JOptionPane.showInputDialog("Masukkan nama file tujuan:");

        if (fileAsal != null && fileHasil != null) {
            try {
                FileInputStream in = new FileInputStream(fileAsal);
                FileOutputStream out = new FileOutputStream(fileHasil);

                int isi;
                while ((isi = in.read()) != -1) {
                    out.write(isi);
                }

                in.close();
                out.close();
                JOptionPane.showMessageDialog(null, "Proses salin selesai!");
            } catch (IOException err) {
                JOptionPane.showMessageDialog(null, "Gagal copy: " + err.getMessage());
            }
        }
    }
}
