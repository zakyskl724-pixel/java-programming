
import java.util.Scanner;
// Baris ini mengimpor class scanner dari package java.util,scanner supaya kita bisa membaca input dari keyboard

public class konversiBulanKe1 {
// Mendefinisikan class dengannama konversiBulanKe1, semua kode utama akan berada di dalam class ini
    public static void main(String[] args) {
    // Method utama yang akandijalan kan pertama kali saat program dijalan kan
        Scanner input = new Scanner(System.in);
        // Membuat objek input dari clas scanner untuk membaca data yang diketikn oleh pengguna lewat keyboard (System.in)


        System.out.print("Inputkan angka hari: ");
        // Menampilkan teks pada layar agar pengguna tahu harus memasukan angka (1-7)
        int angkahari = input.nextInt();
        // Membaca angka yang dimasukkan pengguuna dari keyboard, lalu menyimpannya ke dalam variabel angkaHari(tipe data Int)


        switch (angkahari) {
        // Memulai struktur percabangan switch-case
            case 1:
                System.out.println("Hari Minggu");
                break;
                // Jika angkaHari bernilai 1, maka akan mencetak "Hari Minggu"
            case 2:    
              System.out.println("Hari Senin");
                break;
                // Jika angkaHari bernilai 2, maka akan mencetak "Hari Senin"
            case 3:    
                System.out.println("Hari Selasa");
                break;
                // Jika angkaHari bernilai 3, maka akan mencetak "Hari Selasa"
            case 4:
                System.out.println("Hari Rabu");
                break;
                // Jika angkaHari bernilai 4, maka akan mencetak "Hari Rabu"
            case 5:    
                System.out.println("Hari Kamis");
                break;
                // Jika angkaHari bernilai 5, maka akan mencetak "Hari Kamis"
            case 6:
                System.out.println("Hari Jum\'at");
                break;
                // Jika angkaHari bernilai 6, maka akan mencetak "Hari Jumat"
            case 7:    
                System.out.println("Hari Sabtu");
                break;
                // jika angkaHari bernilai 7, makan akan mencetak "Hari Sabtu"
            default:
                System.out.println("Angka yang anda inputkan tidak tersedia");
                // Jika angka hari bukan 1 sampai 7, maka akan masuk ke default case dan mencetak pesan bahwa angka tidak tersedia
        }
    }
}        
