package p6_pbo;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> angka = new ArrayList<Integer>();
        
        System.out.print("Masukkan Jumlah Elemen Array: ");
        int jml_elmn = input.nextInt();
        
        for (int i = 1; i <= jml_elmn; i++) {
            System.out.print("Angka " + i + ": ");
            angka.add(input.nextInt());
        }
        // Nilai terbesar & terkecil
        int terbesar = Collections.max(angka);
        int terkecil = Collections.min(angka);

        int idxTerbesar = angka.indexOf(terbesar);
        int idxTerkecil = angka.indexOf(terkecil);

        System.out.println("\nNilai Terbesar: " + terbesar + " (Indeks: " + idxTerbesar + ")");
        System.out.println("Nilai Terkecil: " + terkecil + " (Indeks: " + idxTerkecil + ")");
        
//        Jumlahkan semua data array
        int total = 0;
        for (int i = 0; i < angka.size(); i++) {
            total += angka.get(i);
        }
        System.out.println("Total semua elemen: " + total);

        // Rata-rata
        for (int i = 0; i < angka.size(); i++) {
            total += angka.get(i);
        }
        double rata = (double) total / angka.size();
        System.out.println("Rata-rata: " + rata);

        // Jumlah elemen berindeks ganjil (karena npm nya genap)
        int sumGanjil = 0;
        for (int i = 1; i < angka.size(); i += 2) {
            sumGanjil += angka.get(i);
        }
        System.out.println("Jumlah elemen berindeks ganjil: " + sumGanjil);
        // Cek apakah hasil penjumlahan ganjil/genap
        if (sumGanjil % 2 != 0) {
            System.out.println("Hasil penjumlahan indeks ganjil adalah GANJIL.");
        } else {
            System.out.println("Hasil penjumlahan indeks ganjil adalah GENAP.");
        }
        // Array akhir
        System.out.println("\nArray Akhir: " + angka);
    }
}