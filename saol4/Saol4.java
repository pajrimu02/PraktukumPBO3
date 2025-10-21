 
package saol4;
 import java.util.Scanner;

public class Saol4 {
  
        public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Massa (kg): ");
        double m = in.nextDouble();
        System.out.print("Kecepatan (m/s): ");
        double v = in.nextDouble();
        System.out.print("Jari-jari (m): ");
        double r = in.nextDouble();

        double fc = (m * v * v) / r;
        System.out.println("Gaya Sentripetal = " + fc + " N");
    }
}
  


 
 