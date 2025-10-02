package materi_perulangan_lanjutan;

public class Tugas_8 {
    public static void main(String[] args) {
        // loop baris 1-5
        for (int i = 1; i <= 5; i++) {
            // loop kolom 1-5
            for (int j = 1; i <= 5; j++) {
                // menampilkan tabel perkalian
                System.out.print(i * j + "\t");
            }
            // menambhakan baris baru
            System.out.println();
        }
    }
    
}
