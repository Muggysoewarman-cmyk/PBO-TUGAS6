package p6_pbo;

import java.util.ArrayList;

public class soal2 {
    public static void main(String[] args) {
        ArrayList<String> mobil = new ArrayList<String>();
        
//      Menambahkan data pada array
        mobil.add("Tesla");
        mobil.add("Suzuki");
        mobil.add("Civic");
        mobil.add("Mazda");
        mobil.add("BMW");
        
//      Ubah data suzuki
        mobil.set(1, "Toyota");
        
//      Menampilkan data yang telah di ubah
        System.out.println(mobil.get(1));

    }
}