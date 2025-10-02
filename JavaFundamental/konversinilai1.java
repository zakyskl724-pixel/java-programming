
import java.util.Scanner;
// Mengimpor scanner, kelas dari java yang digunakan untuk membaca input dari keyboard

public class konversinilai1 {
// Mendlekarasikan sebuah class bernama konversinilai1, semua  kode ada didalam class ini
    public static void main(String[] args) {
    // Method utama (main) yang otomatis dijalnkan pertama kali saat program dieksekusi
        Scanner input = new Scanner(System.in);
        // Membuat objek scanner dengan nama input untuk membaca data dari


        System.out.print("Inputkan score angka: ");
        // menampilkan teks kelayar agar user tahu harus memasukan nilai angka

        int score = input.nextInt();
        // Membaca input berupa angka integer dari user dan menyimpannya ke variabel score
        String nilaihuruf;
        // Membuat variabel nilaihuruf bertipe String,  yang nanti akan diisi dengan "A", "B", "C","D", atau "E"


        if (score >= 80 && score <= 100) {
            nilaihuruf = "A";
            // Jika nilai score antara 80 sampai 100 maka nilaihuruf diisi dengan "A"
        } else if (score >= 71 && score <= 80) {
            nilaihuruf = "B";
            // Jika nilai score antar 71 sampai 80, maka nilaihuruf diisi dengan "B"
        } else if (score >= 51 && score <=70) {
            nilaihuruf = "C";
            // Jika nilai score antara 51 sampai 70, maka nilaihuruf diisi dengan "C"
        } else if (score >= 21 && score <= 50) {
            nilaihuruf = "D";
            // Jika nilai score antara 21 sampai 50, maka nilaihuruf diisi dengan "C"
        } else {
            nilaihuruf = "E";
            // Jika nilai score kurang dari 21 atau lebih dari 100, maka otomatis nilainya "E"
        }
        
        System.out.println("Nilainya adalah " + nilaihuruf);
        // Menampilkan hasil konvesi nilai angka yang sudah diubah kehuruf




        
    }
    
}
