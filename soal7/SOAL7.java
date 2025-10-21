 
package soal7;
import java.util.Scanner; 

public class SOAL7 {
 
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);

        System.out.print("Masukkan jumlah novel yang akan dicetak: ");
        int jumlah = in.nextInt();
        System.out.print("Masukkan tebal novel (lembar per novel): ");
        int tebal = in.nextInt();
        System.out.print("Masukkan waktu cetak per lembar (detik): ");
        int waktuPerLembar = in.nextInt();

        int totalDetik = jumlah * tebal * waktuPerLembar;

        int hari = totalDetik / 86400;
        int sisaHari = totalDetik % 86400;
        int jam = sisaHari / 3600;
        int sisaJam = sisaHari % 3600;
        int menit = sisaJam / 60;
        int detik = sisaJam % 60;

        System.out.println("\nTotal waktu mencetak:");
        System.out.println(hari + ": hari");;
        System.out.println(hari + ": hari");
        System.out.println(jam + ": jam");
        System.out.println(menit + ": menit");
        System.out.println(detik + ": detik");
    }
    
}

 