package JavaFundamental;

import java.util.Scanner;

public class tugasLat1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        System.out.print("inputkan Nama Lengkap: ");
        String nama = input.nextLine();

        
        System.out.print("Inputkan Usia: ");
        int usia = input.nextInt();


        System.out.print("Inputkan kota asal: ");
        String kota = input.next();


        System.out.print("Inputkan tinggi: ");
        Double tinggi = input.nextDouble();


        System.out.println("============= OUTPUT =============");
        System.out.println("Nama Lengkap = " + nama);
        System.out.println("Usia = " + usia);
        System.out.println("Kota Asal = " + kota);
        System.out.println("Tinggi = " + tinggi);
    }
}





    

