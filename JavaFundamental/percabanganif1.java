
import java.util.Scanner;
// engimpor Scanner dari library java.util,yang digunakan untuk membaca input dari keyboard

public class percabanganif1 {
 // Mnedefinisikan sebuah class degan nama percabanganif1.Setiap program Java harus memiliki class sebagai wadah utama
    public static void main(String[] args) { 
     // Method utama (main) yang akan djalankan pertama kali ketika program di eksekusi
        Scanner input = new Scanner(System.in);
        // Membuat objek scanner bernama input untuk membaca data dari keyboard (system.in)
        int belanja;
        // Mendlekarasikan variabel belanja bertipe int ntuk menyimmpan total belanja pengguna


        System.out.print("Iputkan total belanja Anda");
        // Menampilkan teks ke layar
        belanja = input.nextInt();
        // membaca input angka dari user, lalu menyimpannya ke variabel belanja


        if (belanja >= 500000) 
        // Struktur percabangan if, jika nilai belanja lebih besar atau sama dengan nilai 500000, maka blok kode di dalam kurung akan dijalankan
            System.out.println("Selamat! Anda mendapatkan hadiah gantungan kunci");
            // Menampilkan teks ke layar jika syarat if terpenuhi
        }
    }    
}
