
import java.util.Scanner;

public class Tugas_10 {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        String jawabanUser = "";


        while (!jawabanUser.equalsIgnoreCase("ya")) {
            System.out.print("apakah anda yakin ingin keluar? Jawab (ya/tidak): ");
            jawabanUser = input.nextLine();
    }   }
  
    
}
