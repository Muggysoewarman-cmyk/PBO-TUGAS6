package p6_pbo;


import java.util.Scanner;

public class soal4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = input.nextInt();
        input.nextLine();

        String[] nama = new String[jumlah];
        int[] nilai = new int[jumlah];

        // Input data mahasiswa
        for (int i = 0; i < jumlah; i++) {
            System.out.print("Nama mahasiswa ke-" + (i+1) + ": ");
            nama[i] = input.nextLine();

            System.out.print("Nilai: ");
            nilai[i] = input.nextInt();
            input.nextLine(); 
        }

        // Output tabel
        System.out.println("\nDaftar Nilai Mahasiswa");
        System.out.println("No\tNama\t\tNilai\tStatus");

        for (int i = 0; i < jumlah; i++) {
            String status = (nilai[i] >= 50) ? "Lulus" : "Tidak Lulus";
            System.out.println((i+1) + "\t" + nama[i] + "\t\t" + nilai[i] + "\t" + status);
        }

        input.close();
    }
}