import java.util.Scanner;

public class EvaluasiUKL5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan jumlah siswa!:");
        int jumlahSiswa = input.nextInt();
        int Awal =1;
        int nilai,temp = 0;

        while (Awal <= jumlahSiswa);
        System.out.println("Nilai siswa"+Awal);
        nilai = input.nextInt();
        temp += nilai;
        Awal++;

    double rata = temp/jumlahSiswa;
    System.out.println("Rata-rata kelas dengan jumlah"+jumlahSiswa+"Adalah "+rata);
    input.close();


    }
}
