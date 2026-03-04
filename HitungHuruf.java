import java.io.*;

public class HitungHuruf {
    public static void main(String[] args) {
        String pathFile = "tes.txt";
        int a=0, i=0, u=0, e=0, o=0;

        try {
            FileReader fr = new FileReader(pathFile);
            int data;
            while ((data = fr.read()) != -1) {
                char huruf = Character.toLowerCase((char) data);

                if (huruf == 'a') a++;
                else if (huruf == 'i') i++;
                else if (huruf == 'u') u++;
                else if (huruf == 'e') e++;
                else if (huruf == 'o') o++;
            }
            fr.close();

            System.out.println("Hasil Hitung Vokal:");
            System.out.println("A:" + a + " I:" + i + " U:" + u + " E:" + e + " O:" + o);
        } catch (Exception e_log) {
            System.out.println("Ada masalah: " + e_log.getMessage());
        }
    }
}