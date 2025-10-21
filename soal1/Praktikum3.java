package praktikum3;
import java.util.Scanner;
public class Praktikum3 {

    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
       
       int TotalGaji;
       int PajakPenhasilan;
       int GajiBersih;
       
       
       
        System.out.print("Masukan Nomor Induk Karyawan : ");
        int NIKa = in.nextInt();
        in.nextLine();
        
        System.out.print("Masukan Nama Karyawan : ");
        String nama = in.nextLine();
        
        System.out.print("Masukan Alamat Karyawan : ");
        String almt = in.nextLine();
        
        System.out.print("Masukan Jabatan Karyawan : ");
        String jb = in.nextLine();
    
        System.out.print("Masukan Gaji Pokok Karyawan : ");
        int p1 = in.nextInt();
        
        System.out.print("Masukan Tunjangan Jabatan Karyawan : ");
        int p2 = in.nextInt();
        
         System.out.print("Masukan Tunjangan Istri Karyawan : ");
        int p3 = in.nextInt();
        
         System.out.print("Masukan Tunjangan Anak Karyawan : ");
        int p4 = in.nextInt();
        
        TotalGaji = (p1 + p2 + p3 + p4);
        PajakPenhasilan = (int) (0.1 * (p1 + p2 + p3));
        GajiBersih = TotalGaji - PajakPenhasilan;
        
        System.out.println("\n\nNomor Induk Karyawan \t: " + NIKa);
        System.out.println("Nama Karyawan \t\t: " + nama );
        System.out.println("Alamat \t\t\t: " + almt);
        System.out.println("Jabatan \t\t: " + jb);
        System.out.println("Gaji Pokok \t\t: " + p1);
        System.out.println("Tunjangan Jabatan \t: " + p2);
        System.out.println("Tunjangan Istri \t: " + p3);
        System.out.println("Tunjangan Anak \t\t: " + p4);
        System.out.println("Total Gaji \t\t: " + TotalGaji);
        System.out.println("Pajak Penghasilan \t: " + PajakPenhasilan);
        System.out.println("Gaji Bersih \t\t: " + GajiBersih);
    }
    
}
