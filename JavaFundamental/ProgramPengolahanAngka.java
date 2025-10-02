import java.util.Scanner;
// Mengimpor class scanner dari package java.util.scanner supaya kita bisa menerima input dari keyboard

public class ProgramPengolahanAngka {
// Mendeklarasikan sebuah class dengan nama ProgramPengolahanAngka
    public static void main(String[] args) {
    // Method main () adalah titk awal eksekusi program
        Scanner input = new Scanner(System.in);
        int angka1 = 0, angka2 = 0;
        // Membuat scannner bernama input untuk membuat input dari keyboard  
        // membuat dua variabel angka1 dan angka2 bertipe angka2 bertipe int, massing masing si instalasi dengan 0
    

        System.out.println("Pilihan menu");
        System.out.println("1. Penentuan Angka Terbesar");
        System.out.println("2. Penentuan Angka Ganjil Dan Genap");
        System.out.print("Masukkan pilihan anda");
        int pilihanmenu = input.nextInt();
        // Menampilkan daftar menu kapada user
        // Meminta user memasukan angka pilihan (1 atau 2)
        // Menyimpan hasil input ke variabel piihanmu

        switch (pilihanmenu) {
        // membuat percabangan switch case untuk mengecek menu yang dipilih user
            case 1:
                System.out.print("Inputkan Angka Pertama");
                angka1 = input.nextInt();


                System.out.print("Inputkan Angka Kedua");
                angka2 = input.nextInt();

                if (angka1 > angka2) {
                  System.out.println("Angka pertama: " + angka1 + "lebih besar dari angka kedua: " + angka2);
                } else {
                  System.out.println("Angka kedua: " + angka2 + " lebih bessar dari angka pertama: " + angka1);
                }
                break;  
                // Jika user memilih menu 1, program meminta dua angka
                // Mengecek mana yang lebbih besar dengan if (angka1>angka2
                // Menampilkan hasil perbandingan
                // break; menghentikan eksekusi switch agar tidak lanjut ke case berikutnya
            case 2:
                System.out.println("Inputkan Angka Pertama: ");
                angka1 = input.nextInt();


                System.out.println("Inputkan Angka Kedua: ");
                angka2 = input.nextInt();


                if (angka1 % 2 == 0) {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP");
                } else {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL");
                }
                break;
            default:
            // Jika user memilih menu 2, program meminta 2 angka
            // Mengecek apakah angka1 habis dibagi2 (angka1 % 2 == 0) genap,jika tidak ganjil
            // mengecek angka2 dengan logika yang sama
            // break; menghentikan switch setelah selesai
                System.out.println("Pilihan Anda tidak tersedia");  
                // Jika user memasukan angka selain 1 atau 2 program akan menampilkan pesan eror ini      
               
        }
    }
}    
    

