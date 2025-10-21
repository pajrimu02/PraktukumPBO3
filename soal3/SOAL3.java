package soal3;
 import java.util.Scanner;


public class SOAL3 {
 
    public static void main(String[] args) {
      
        try (Scanner in = new Scanner(System.in)) {
            System.out.print("Masukkan nama     : ");
            String nama = in.nextLine();
            
            System.out.print("Masukkan ID       : ");
            int id = in.nextInt();
            
            System.out.print("Masukkan umur     : ");
            int umur = in.nextInt();
            
            System.out.print("Masukkan kelas    : ");
            int kelas = in.nextInt();
            
            
            
            System.out.println("\n=== HASIL INPUT SCANNER ===");
            System.out.println("Nama       : " + nama);
            System.out.println("ID         : " + id);
            System.out.println("Umur       : " + umur);
            System.out.println("Kelas      : " + kelas);
        }
    }
    
}




 



 
    