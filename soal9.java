package p6_pbo;

public class soal9 {
    public static void main(String[] args) {
       int[] age = {12,4,5,2,6};
       
        System.out.println("perulangan Biasa");
        for (int i = 0; i < age.length; i++) {
            System.out.print(age[i] + " ");
        }
        
        System.out.println(" ");
        
        System.out.println("Perulangan For-each");
        for (int j : age) {
            System.out.print(j + " ");
        }
        
        System.out.println(" ");
        
    }
}