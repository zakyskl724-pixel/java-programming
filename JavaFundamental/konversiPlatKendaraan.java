
import javax.swing.JOptionPane;
// Mengimpor JOptionPane dari package java.swing.JOptionPane

public class konversiPlatKendaraan {
    public static void main(String[] args) {
    // Method main () adalah titik awal eksekusi program di java
        String platnomor = JOptionPane.showInputDialog("Inputkan kode plat nomor kendaraan");
        // Menampilkan unput dialog box dengan pesan "Inputkan kode plpat nomor kendaraan"
        // Nilai yang diketik oleh user (huruf kode plat) akan disimpan dalam variabel platnomor bertipe String


        switch (platnomor) {
        // Membuat struktur percabangan switch-case yang akan mengecek nilai platnomor (huruf yang dinput)
            case "P":
                System.out.println("Jember, Bnyuwangi, Bondowoso, Stiubondo");
                break;
                // Jika input adalah "P", maka program mencetak "Jember, Banyuwangi, Bondowoso, Situbondo"
            case "N":
                System.out.println("Lumajang, Probolinggo, Pasuruan, Malang");
                break;
                // JIka input adalah "N", maka program mencetak "Lumajang, Probolinggo, Pasuruan, Malang"
            case "L":
                System.out.println("Surabaya");
                break;
                // Jika input adalah "L", maka program mencetak "Surabaya"
            default:
                System.out.println("Yang Anda inputkan tidak tersedia dalam data kami");
                // Jika input tidak sama dengan "P", "N", atau "L" maka masuk default dan menampilkan pesan bahwa kode yang diinput tidak ada
        }        
    }            
}    


