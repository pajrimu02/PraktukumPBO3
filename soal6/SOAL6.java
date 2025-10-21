 
package soal6;
import java.util.Scanner;
 
public class SOAL6 {
 
    
        public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan waktu pertama (detik): ");
        int waktu1 = in.nextInt();

        System.out.print("Masukkan waktu kedua (detik): ");
        int waktu2 = in.nextInt();

        int selisih;

        if (waktu1 > waktu2) {
            selisih = waktu1 - waktu2;
        } else {
            selisih = waktu2 - waktu1;
        }

        System.out.println("Selisih waktu = " + selisih + " detik");
    }
}
    
 