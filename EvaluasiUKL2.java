import java.util.Scanner;

public class EvaluasiUKL2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Meminta input dari konsumen
        System.out.println("Masukkan Bilangan anda!");
        int Bilangan = input.nextInt();

        //Menentukan ganjil atau genap
        if (Bilangan % 2 == 0 ){
            System.out.println("Bilangan "+ Bilangan +" Yaitu Genap");
        } else{
            System.out.println("Bilangan "+ Bilangan +" Yaitu Ganjil");
        }
    }
}
