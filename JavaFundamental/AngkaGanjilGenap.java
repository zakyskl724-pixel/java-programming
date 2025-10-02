import java.util.Scanner;
// Mengimpor class scanner dari package java.util.scanner supaya kita bisa membaca input dari keyboard

public class AngkaGanjilGenap {
// Mendefinisikan sebuah class bernama AngkaGanjilGenap
    public static void main(String[] args) {
    // Method main() adalah titik awal eksekusi program
        Scanner input = new Scanner(System.in);
        // Membuat objek input dari class scanner untuk menerima data yang diketik ooleh user


        System.out.print("Inputkan Angka Pertama: ");
        int angka1 = input.nextInt();
        // Menampilkan teks "Inputkan Angka Pertama" pada layar
        // Membaca angka yang dimasukkan user dan menyimpan pada variabel angka1


        System.out.print("Inputkan Angka Kedua: ");
        int angka2 = input.nextInt();
         // Menampilkan teks "Inputkan Angka Kedua" pada layar
        // Membaca angka yang dimasukkan user dan menyimpan pada variabel angka2




        if (angka1 % 2 == 0) {
            System.out.println("angka pertma: " + angka1 + " adalah BILANGAN BUKAN GENAP");
        } else {
            System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");
        }
        // angka1 % 2 artinya menghitung sisa pembagian angka1 dengan 2
        // Jika hasilnya 0 maka angka1 adalah bilangan genap
        // Jika tidak maka angka1 adalah bilngan ganjil

        

        if (angka2 % 2 == 0) {
            System.out.println("angka pertma: " + angka1 + " adalah BILANGAN BUKAN GENAP");
        } else {
            System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");
        }// angka2 % 2 artinya menghitung sisa pembagian angka2 dengan 1
        // Jika hasilnya 0 maka angka1 adalah bilangan genap
        // Jika tidak maka angka1 adalah bilngan ganjil

    }
}
