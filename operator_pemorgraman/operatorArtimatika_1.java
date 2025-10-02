package operator_pemorgraman;
// package operator_pemorgraman merupakan deklarasi nama paket
// atau folder lokasi penyimpanan file javanya
// File operatorArtimatika merupakan nama file yang berisi kode program 
// yang disimpan di package operator_pemorgraman
import java.util.Scanner;
// mengimpor class Scanner dari library java.util.Scanner digunakan untuk membaca input dari keyboard

public class operatorArtimatika_1 {
// membuat sebuah class dengan nama operatorAritmatika_1. Semua kode program ada didalam class ini    
    public static void main(String[] args) {
    // Fungsi utama program (main) tempat eksekusi dimulai
        Scanner input = new Scanner(System.in);
        // Membuat objek Scanner bernama input untuk membaca data yang diketik user melalui keyboard 
        Scanner input = new Scanner(System.in);
        // Menampilkan pesan "Inputkan alas:" di layar
        int alas = input.nextInt();
        // program menungggu user mengetik angka, lalu menyimpannya ke variable alas

        int tinggi = input.nextInt();
        // Menampilkan pesan "Inputkan tinggi:"di layar
        int tinggi = input.nextInt();
        // Program menunggu user mengetik angka lagi,lalu  menyimpan ke variabel tinggi

        double luasSegitiga = 0.5 * (alas * tinggi);
        System.out.println("\nMaka Luas Segitiga = " + luasSegitiga);
        // menghitung luas segitiga dengan rumus
    }     
}

    

