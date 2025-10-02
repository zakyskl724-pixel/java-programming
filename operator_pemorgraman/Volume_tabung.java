
import java.util.Scanner;

public class Volume_tabung {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Inputkan phl: ");
        int phl = input.nextInt();

        System.out.print("Inputkan jari-jari: ");
        int jari2 = input.nextInt();

        System.out.print("Inputkan tinggi: ");
        int tinggi = input.nextInt();

        double volumetabung = 3.14 * jari2 * jari2 * tinggi;
        System.out.println("\nMaka Volume Tabung: " + volumetabung);
     }    







}
