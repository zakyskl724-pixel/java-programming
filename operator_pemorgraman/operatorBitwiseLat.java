
import java.util.Scanner;

import javax.imageio.stream.ImageInputStream;

public class operatorBitwiseLat {
    public static void main(String[] args) {
         

        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nilai A");
        int a = input.nextInt();
        System.out.println("Masukkan Nilai B");
        int b = input.nextInt();


        int hasil;


        hasil = a & b;
        System.out.println("Hasil dari a & b : " + hasil );


        hasil = a | b;
        System.out.println("Hasil dari a | b : " + hasil );


        hasil = a ^ b;
        System.out.println("Hasil dari a ^ b " + hasil );


        hasil = ~a;
        System.out.println("Hasil dari ~a : " + hasil );


        hasil = a << 2;
        System.out.println("Hasil dari << 2 : " + hasil );


        hasil = b >> 2;
        System.out.println("Hasil dari b >> 2 : " + hasil );

        












        
    }
    
}
