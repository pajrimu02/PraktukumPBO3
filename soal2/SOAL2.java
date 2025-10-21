package soal2;

import java.io.*;

public class SOAL2 {
    public static void main(String[] args) throws IOException {
         
        DataInputStream dis = new DataInputStream(System.in);
        DataOutputStream dos = new DataOutputStream(System.out);

         
        BufferedReader br = new BufferedReader(new InputStreamReader(dis));

         
        dos.writeBytes("Nama Pembeli : ");
        dos.flush();
        String nama = br.readLine();

        dos.writeBytes("Total Belanja (Rp): ");
        dos.flush();
        double totalBelanja = Double.parseDouble(br.readLine());

        dos.writeBytes("Diskon (%) : ");
        dos.flush();
        double diskon = Double.parseDouble(br.readLine());

        double potongan = totalBelanja * (diskon / 100);
        double totalBayar = totalBelanja - potongan;

        dos.writeBytes("Uang Bayar (Rp): ");
        dos.flush();
        double uangBayar = Double.parseDouble(br.readLine());

        double kembalian = uangBayar - totalBayar;

       
        dos.writeBytes("\n=== STRUK PEMBELIAN ===\n");
        dos.writeBytes("Nama Pembeli : " + nama + "\n");
        dos.writeBytes("Total Belanja : Rp " + totalBelanja + "\n");
        dos.writeBytes("Diskon : " + diskon + "%\n");
        dos.writeBytes("Total Bayar : Rp " + totalBayar + "\n");
        dos.writeBytes("Uang Bayar : Rp " + uangBayar + "\n");
        dos.writeBytes("Kembalian : Rp " + kembalian + "\n");
        dos.writeBytes("========================\n");
        dos.flush();  
    }
}
