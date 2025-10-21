 
package soal5;
import java.io.*;
public class SOAL5 {
public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Input jumlah buah pertama
        System.out.print("Masukkan jumlah buah pertama pcs: ");
        int buah1 = Integer.parseInt(br.readLine());

        // Input jumlah buah kedua (pcs per kotak)
        System.out.print("Masukkan jumlah buah kedua pcs: ");
        int buah2 = Integer.parseInt(br.readLine());

        // Input jumlah kotak buah kedua
        System.out.print("Masukkan jumlah tetangga yang di kasih dari buah kedua: ");
        int tetangga = Integer.parseInt(br.readLine());

        // Input jumlah buah busuk
        System.out.print("Masukkan jumlah buah busuk yang dikembalikan: ");
        int busuk = Integer.parseInt(br.readLine());

        // Hitung total buah yang masih bagus
        int totalBuah = buah1 + (buah2 *  tetangga) - busuk;

        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Buah pertama       : " + buah1 + " pcs");
        System.out.println("Total buah kedua    : " + (buah2 *  tetangga) + " pcs");
        System.out.println("Buah busuk         : " + busuk + " pcs");
        System.out.println("Total buah dibeli  : " + totalBuah + " pcs");
    }
   
    
    




 


 
    
}
