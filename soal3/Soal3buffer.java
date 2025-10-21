 
package soal3;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Soal3buffer {
        public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Masukkan nama  : ");
        String nama = br.readLine();

        System.out.print("Masukkan umur  : ");
        int umur = Integer.parseInt(br.readLine());

        System.out.print("Masukkan kelas : ");
        int kelas = Integer.parseInt(br.readLine());

        System.out.println("\n=== HASIL INPUT BUFFEREDREADER ===");
        System.out.println("Nama  : " + nama);
        System.out.println("Umur  : " + umur);
        System.out.println("Kelas : " + kelas);
}

}
 
 
