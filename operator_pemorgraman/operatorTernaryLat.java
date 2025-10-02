import java.util.Scanner;

public class operatorTernaryLat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Jawab pertanyaan demgam memasukkan (ya atau (tidak)");
        System.out.println("Apakah nilai akademik kamu lebih dari 70?");
        String a = input.next();
        System.out.println("Apakah ketidakhadiran kamu selama 1 semester kurang dari 10?");
        String b = input.next();


      String hasil;


      // contoh operator ternary
      hasil = a.equals("ya") && b.equals("ya") ? "Selamat kamu naik kelas... :)" : "Semangat belajar lagi";
      System.out.println(hasil);


      hasil = a.equals("tidak") && b.equals("tidak") ? "Maaf, kamu tidak naik kelas" : "Pertahankan nilaimu";
      System.out.println(hasil);
    }
}





        
    
    

