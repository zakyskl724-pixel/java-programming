
import java.util.Scanner;

public class hummatech1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        System.out.println("PT.Hummatech.");
        System.out.println("=============");
        System.out.print("Apakah anda bersedia bekerja dalam jangka panjang  di perusahaan ini? : ");
        String a = input.next();
        System.out.print("Apakah anda sanggup untuk bekerja di perusahaa ini? : ");
        String b = input.next();
        System.out.print("Apakah anda bersedia menanggung resiko bila ada kesalahan? : ");
        String c = input.next();


        String hasil;


        hasil = a.equals("ya") && b.equals("ya") && c.equals("ya") ? "Selamat kamu diterima....:) " : "Semangat jangan menyerah!";
        System.out.println(hasil);

    }
    
}
