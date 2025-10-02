
import java.io.BufferedReader;
import java.io.InputStreamReader;
// Mengimpor class
// Bufferedreader untuk membaca input berupa teks dari keyboard
// InputStream Reader sebagai jembatan antara System.in (input stream) dengan BufferedReader

public class penentuanhargaLat1 {
// Mendefinisikan sebuah class bernama penentuanhargaLat1. semua kode program ada didalam class ini
    public static void main(String[] args) {
    // Method utama main, titik awal eksekusi program java
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        // Membuat objek input dari BufferedReader untuk membaca teks dari keyboard


        System.out.print("Merknya apa: ");
        String merk = input.readLine();
        // Menampilkan teks "Merk nya apa:" lalu membaca input merk dari user, hasilnya disimpan ke variabel merk (tipe string)


        int ukuran = 0;
        int harga = 0;
        // Mendeklarasikan variabel
        // Ukuran untuk menyimpan ukuran barang
        // harga untuk menyimpan harga barang yang dihitung


        if (merk.equals("ABC")) {
            // Mengecek apakah input merk sama dengan "ABC"
            System.out.print("Ukurannya apa: ");
            ukuran = Integer.parseInt(input.readLine());
            // jika merk = "ABC" maka program menanyakan ukuran


            if (ukuran >= 26 && ukuran <= 30) {
                harga = 160000;
            } else if (ukuran >= 31 && ukuran <= 34) {
                harga = 180000;    
            }
            // Menentukan harga berdasarkan ukuran


            System.out.println("Merk: " + merk);
            System.out.println("Ukuran: " + ukuran);
            System.out.println("Harga: Rp. " + harga);
            // Menampilkan data merk, ukuran, dan harga yanng sudah diproses sebelumnya
        } else if(merk.equals("DEF")) {
            System.out.print("Ukurannya apa: ");
            ukuran = Integer.parseInt(input.readLine());
            // Program meminta user untuk memasukan ukuran
            // Input.readline() membaca input berupa string
            // Integer.parseInt() mengubah string input tadi menjadi angka integer dan disimpan ke variabel ukuran


            if (ukuran >= 26 && ukuran <= 30) {
                harga = 210000;
            } else if (ukuran >= 31 && ukuran <= 34) {   
                harga = 210000;
            }
            // Jika ukuran antara 26 - 30, maka harga = 210000
            // Jika ukuran antara 31 - 34, harga juga = 210000

            System.out.println("Merek: " + merk);
            System.out.println("ukuran: " + ukuran);
            System.out.println("Harga: Rp. " + harga);
            // Menampilkan kembali hasil akhir
        }    
            
            










     



    }

    
}
