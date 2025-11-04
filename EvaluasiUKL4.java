import java.util.Scanner;

public class EvaluasiUKL4 {
    public static void main(String[] args) {
        int phi =22/7;
        
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan rusuk: ");
        int Rusuk = input.nextInt();
        double r = (Rusuk*Rusuk);
        System.out.println();
        System.out.println("Masukkan Tinggi(cm): ");
        int Tinggi = input.nextInt();

        //Hitungan
        double volume = phi * r * Tinggi;
        double keliling = 2 * phi * r;

        //Output
        System.out.println();
        System.out.println("Hasil volume Tabung: "+ volume);
        System.out.println("Hasil keliling Tabung: "+keliling);
    }
}
