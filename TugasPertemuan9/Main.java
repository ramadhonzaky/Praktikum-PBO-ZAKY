package TugasPertemuan9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n====================================================");
            System.out.println("       PRAKTIKUM PEWARISAN SIFAT OBJEK (OOP)        ");
            System.out.println("====================================================");
            System.out.println("1. Klasifikasi Hewan Berdasarkan Jumlah Kaki");
            System.out.println("2. Menghitung Luas Segitiga (Akses protected)");
            System.out.println("3. Menghitung Volume Kubus (Akses private & public)");
            System.out.println("4. Pewarisan Class Hewan & Kucing");
            System.out.println("5. Pewarisan Class Produk (Komik & Games)");
            System.out.println("6. Produk Lanjutan (Jumlah Halaman & Waktu Main)");
            System.out.println("7. Jalankan Semua Program");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-7): ");
            pilihan = input.nextInt();
            System.out.println();

            switch (pilihan) {
                case 1 -> KlasifikasiHewan.jalankan();
                case 2 -> LuasSegitiga.jalankan();
                case 3 -> VolumeKubus.jalankan();
                case 4 -> HewanKucing.jalankan();
                case 5 -> ProdukDasar.jalankan();
                case 6 -> ProdukLanjutan.jalankan();
                case 7 -> {
                    KlasifikasiHewan.jalankan();
                    System.out.println("\n----------------------------------------------------");
                    LuasSegitiga.jalankan();
                    System.out.println("\n----------------------------------------------------");
                    VolumeKubus.jalankan();
                    System.out.println("\n----------------------------------------------------");
                    HewanKucing.jalankan();
                    System.out.println("\n----------------------------------------------------");
                    ProdukDasar.jalankan();
                    System.out.println("\n----------------------------------------------------");
                    ProdukLanjutan.jalankan();
                }
                case 0 -> System.out.println("Program selesai.");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);

        input.close();
    }
}