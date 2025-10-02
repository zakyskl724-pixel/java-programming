import java.io.*;
// Mengimpor library java.io yang berisi class untuk input/output 9seperti BufferedReader, InputStreamReader).

public class operatorAritmatika_2 {
    // Membuat sebuah class dengan nama operatorAritmatika_2. semua program ada disini
    public static void main(String[] args) throws IOException {
        // Fungsi utama main() tempat program diumlai berjalan
        // throws IOException artinya kalau ada kesalahan input/ouotput, program bisa melempar error (wajib ditulis saat pakai BufferedReader)
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        // membuat objek input untuk membaca input dari keyboard
        // System.in = membaca data dari keyboard
        // InputStreamReader + mengubah data input ke bentuk karakter
        // BuffferedReader = menyimpan data sementara agar bisa dibaca baris per baris

        System.out.print("Inputkan nilai a: ");
        int a = Integer.parseInt(input.readLine());
        // Menampilkan tekas "Inputkan nilai a:" ke layar.
        // input.readline()membaca input dari keyboard daalam bentuk String.
        // Integer.parseInt()mengubah String menjadi integer.
        // Nilainya disimpan ke variabel a.
     

        System.out.print("Inputkan nilai b: ");
        int b = Integer.parseInt(input.readLine());
        // Sama seperti sebelumnya hanya saja untuk memasukan nilai b.

        System.out.print("Inputkan nilai c: ");
        int c = Integer.parseInt(input.readLine());
        // sama juga seperti sebelumnya hanya saja untuk memasukan nilai c

        int hasil = a + b * c;
        // Menghitung ekspresi matematika a + b * c sesuai aturan operator
        System.out.println("\nMaka Hasil Perhitungan = " + hasil);
        // Menampilkan hasil ke layar.
        // \n membuat baris baru sebelum teks.
    \

    }    
}    





















