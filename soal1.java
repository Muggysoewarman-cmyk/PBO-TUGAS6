package p6_pbo;

public class soal1 {
    public static void main(String[] args) {
        
//        Langsung isi
        System.out.println("Model Array 1");
        int angka1[]={12,23,9,4,2,6};
        for (int i  : angka1) {
            System.out.print( i + " ");
        }
        
        System.out.println(" ");
        System.out.println(" ");
        
//        Deklarasi lalu isi manual
        System.out.println("Model Array 2");
        int angka2[] = new int[4];
        angka2[0]=10;
        angka2[1]=22;
        angka2[2]=33;
        angka2[3]=44;
        for (int i = 0; i < angka2.length ; i++) {
            System.out.println("Angka [" + i + "] = " + angka2[i]);
        }
        
        System.out.println("");
        System.out.println("");
        
//        Deklarasi sekaligus alokasi
        System.out.println("Model Array 3");
        int[] angka3 = new int[]{55, 66, 77, 88};
        for (int i : angka3) {
            System.out.println(i + " ");
        }
        
        
    }
 
}