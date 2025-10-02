
import java.util.Scanner;
// Mengimpor class Scanner dari package java.util supaya kita bisa membaca input dsri keyboard

public class AngkaTerbesar {
// Mendefinisikan sebuah class bernama angkaTerbesar. semua kode program akan berada di dalam class ini
    public static void main(String[] args) {
    // Method main () adalah titik awal eksekusi program di java
        Scanner input = new Scanner(System.in);
        // Membuat objek input dari clas Scanner untuk membaca data yang dimasukkan melalui keyboard


        System.out.print("Inputkan Angka Pertama");
        int angka1 = input.nextInt();
        // Menampilkan pesan "Inputkan Angka Pertama: " agar user tahu harus mengisi angka pertama
        // Input nextInt() akan membaca angka yang diketik user, lalu menyimpannya ke variabel angka1


        System.out.print("Inputkan Angka Kedua");
        int angka2 = input.nextInt();
        // Menampilakan pesan "Inputkan Angka Kedua: " agar user tahu harus mengisi angka kedua
        //n Input nextInt() akan membaca angka yang diktik user, lalu menyimpannya ke variabel angka

        if (angka1 > angka2) {
            System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua: " + angka2);
        } else {
            System.out.println("Angka Pertama: " + angka1 + " lebih besar dari angka pertama: " + angka1);
        }     
    }   // if (angka1-angka2) mengecek apaka angka1 lebih besar dari pada angka2
}    

