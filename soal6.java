package p6_pbo;

import java.util.Scanner;

public class soal6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan jumlah data: ");
            int n = input.nextInt();
            input.nextLine();  

            int[] data = new int[n];

            for (int i = 0; i < n; i++) {
                System.out.print("Angka ke-" + (i + 1) + " : ");
                data[i] = input.nextInt();
                input.nextLine();  
            }

            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i];
            }

            double rata = (double) total / n;
            System.out.println("Rata-rata = " + rata);

        } catch (Exception e) {
            System.out.println("Error! Input harus berupa bilangan.");
        }
    }
}