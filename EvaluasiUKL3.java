import java.util.Scanner;

public class EvaluasiUKL3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan angka faktorial anda!");
        int angkaFaktorial = input.nextInt();

        int hasil =1;

        for (int i = 0; i < angkaFaktorial; i++) {
            hasil *=i;
        }
        System.out.println("Hasil dari faktorial "+ angkaFaktorial  +" Hasil "+hasil);
    }
}
