import java.util.Scanner;

public class EvaluasiUKL1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //input dari customer
        System.out.println("Masukkan Jarak tempuh paket (km)");
        double Jarak = input.nextDouble();
        System.out.println("Masukkan Berat paket (kg)");
        double Berat = input.nextDouble();
        System.out.println("Masukkan Panjang paket (cm)");
        double Panjang = input.nextDouble();
        System.out.println("Masukkan Lebar paket (cm)");
        double Lebar = input.nextDouble();
        System.out.println("Masukkan Tinggi paket (cm)");
        double Tinggi = input.nextDouble();
        //hitung volume
        double volume = Panjang*Lebar*Tinggi;
        //hitung biaya berdasarkan jarak
        double biayaPerKg;
        if (Jarak <= 10) {
            biayaPerKg = 4250;
        } else {
        biayaPerKg = 6000;
        }
        double BiayaBerat = Berat*biayaPerKg;
        // Tambahkan biaya volume jika melebihi 100 cm^3
        double biayaVolume = (volume > 100) ? 50000 : 0;
        //Hitung total biaya
        double totalBiaya = BiayaBerat + biayaVolume;
        //Tampilkan hasil
        System.out.println("\n--- Rincian Biaya Pengiriman ---");
        System.out.println("Berat Paket: " + Berat + " kg");
        System.out.println("Jarak Tempuh: " + Jarak + " km");
        System.out.println("Volume Paket: " + volume + " cm^3");
        System.out.println("Biaya Berdasarkan Berat: Rp " + BiayaBerat);
        System.out.println("Biaya Tambahan Volume: Rp " + biayaVolume);
        System.out.println("Total Biaya Pengiriman: Rp " + totalBiaya);
    }
}
