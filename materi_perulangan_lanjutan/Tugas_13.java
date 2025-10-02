package materi_perulangan_lanjutan;

import java.util.Scanner;

public class Tugas_13 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Input: ");
        int n = input.nextInt();


        System.out.println("Output: ");
        for (int i = n; i >= 1; i--) {
            for (int j = n; j <= 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
    
    
    

