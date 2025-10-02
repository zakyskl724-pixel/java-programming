
import java.util.Scanner;
// Mengimmpor scanner, kelas dari java yang digunakan untuk membaca input dari keyboard

public class percabanganif2 {
// Mendlekarasikan sebuah class bernama percabanganif2, semua kode ada didalam class ini.    
    public static void main(String[] args) {
    // Method utama (main) yang otomatis dijalankan pertama kali saat program dieksekusi
        Scanner input = new Scanner(System.in);
        // Membuat objek scanner denan nama input untuk membaca data dari keyboard
        int belanja;
        // mendlekarasikan variabel belaja bertipe int untuk mrnyimpan total belanja pengguna


        System.out.print("Inputkan total belanja Anda");
        // Menampilkan pesan ke layar, lalu membaca input angka dari user, hasilnya dimasukkan ke variabel belanja
        belanja = input.nextInt();
        // Baca angka dari keyboard lalu simpan ke variabel belanja


        if (belanja >= 5000000) {
            System.out.println("Selamat! Anda mendapatkan hadiah gantungan kunci");
            // Jika belanja lebih besar atau sama dengan Rp 500.000, maka akan menampilkan pesan bahwa pembeli mendapat hadiah gantungan kunci
        } else { 
            int selisihbelanja = 5000000 - belanja;
            System.out.println("Belanja anda kurang dari Rp. 500.000");
            System.out.println("Silahkan tambah lagi belanjanya senilai Rp. " + selisihbelanja);
            System.out.println("Agar bisa mendapatkan bonus gantungan kunci");
        }// Menghitung selisih belanja: 500000 - belanja dan menyimpannya di variabel selisihbelanja
         // Memberitahu user bahwa belanjanya kurang dari Rp 500.000
         // Memberitahu berapa tambahan belanja yang harus dibayar agar dapat bonus
         // Menutup dengan pesan motivasi untuk belanja lagi supaya dapat bonus gantungan kunci

    }
    
}
