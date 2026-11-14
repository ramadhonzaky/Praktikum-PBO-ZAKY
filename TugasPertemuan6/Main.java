package TugasPraktikum6;

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan = -1;

        do {
            System.out.println("\n==============================================");
            System.out.println("   MENU PRAKTIKUM ARRAY, EXCEPTION & THREAD   ");
            System.out.println("==============================================");
            System.out.println("1.  VariasiArrayInteger");
            System.out.println("2.  UbahNilaiArrayMobil");
            System.out.println("3.  OperasiArraySatuDimensi");
            System.out.println("4.  DaftarNilaiMahasiswa");
            System.out.println("5.  PenjumlahanMatriks");
            System.out.println("6.  RataRataExceptionHandling");
            System.out.println("7.  PewarisanThread");
            System.out.println("8.  BanyakThreadAnak");
            System.out.println("9.  PerulanganArrayAge");
            System.out.println("10. ArrayDataCampuran");
            System.out.println("11. Jalankan Semua Program (1 - 10)");
            System.out.println("0.  Keluar");
            System.out.println("==============================================");
            System.out.print("Pilih nomor program (0-11): ");

            String baris = input.nextLine().trim();
            if (baris.isEmpty()) {
                continue;
            }

            try {
                pilihan = Integer.parseInt(baris);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka (0-11)!");
                continue;
            }

            switch (pilihan) {
                case 1:
                    System.out.println("\n=== 1. VariasiArrayInteger ===");
                    VariasiArrayInteger.main(args);
                    break;
                case 2:
                    System.out.println("\n=== 2. UbahNilaiArrayMobil ===");
                    UbahNilaiArrayMobil.main(args);
                    break;
                case 3:
                    System.out.println("\n=== 3. OperasiArraySatuDimensi ===");
                    OperasiArraySatuDimensi.main(args);
                    break;
                case 4:
                    System.out.println("\n=== 4. DaftarNilaiMahasiswa ===");
                    DaftarNilaiMahasiswa.main(args);
                    break;
                case 5:
                    System.out.println("\n=== 5. PenjumlahanMatriks ===");
                    PenjumlahanMatriks.main(args);
                    break;
                case 6:
                    System.out.println("\n=== 6. RataRataExceptionHandling ===");
                    RataRataExceptionHandling.main(args);
                    break;
                case 7:
                    System.out.println("\n=== 7. PewarisanThread ===");
                    PewarisanThread.main(args);
                    jeda(1800);
                    break;
                case 8:
                    System.out.println("\n=== 8. BanyakThreadAnak ===");
                    BanyakThreadAnak.main(args);
                    jeda(600);
                    break;
                case 9:
                    System.out.println("\n=== 9. PerulanganArrayAge ===");
                    PerulanganArrayAge.main(args);
                    break;
                case 10:
                    System.out.println("\n=== 10. ArrayDataCampuran ===");
                    ArrayDataCampuran.main(args);
                    break;
                case 11:
                    System.out.println("\n>>> MENJALANKAN SEMUA PROGRAM (1 - 10) <<<");

                    System.out.println("\n=== 1. VariasiArrayInteger ===");
                    VariasiArrayInteger.main(args);

                    System.out.println("\n=== 2. UbahNilaiArrayMobil ===");
                    UbahNilaiArrayMobil.main(args);

                    System.out.println("\n=== 3. OperasiArraySatuDimensi ===");
                    OperasiArraySatuDimensi.main(args);

                    System.out.println("\n=== 4. DaftarNilaiMahasiswa ===");
                    DaftarNilaiMahasiswa.main(args);

                    System.out.println("\n=== 5. PenjumlahanMatriks ===");
                    PenjumlahanMatriks.main(args);

                    System.out.println("\n=== 6. RataRataExceptionHandling ===");
                    RataRataExceptionHandling.main(args);

                    System.out.println("\n=== 7. PewarisanThread ===");
                    PewarisanThread.main(args);
                    jeda(1800);

                    System.out.println("\n=== 8. BanyakThreadAnak ===");
                    BanyakThreadAnak.main(args);
                    jeda(600);

                    System.out.println("\n=== 9. PerulanganArrayAge ===");
                    PerulanganArrayAge.main(args);

                    System.out.println("\n=== 10. ArrayDataCampuran ===");
                    ArrayDataCampuran.main(args);

                    System.out.println("\n>>> SEMUA PROGRAM SELESAI DIJALANKAN <<<");
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Masukkan angka 0 - 11.");
            }
        } while (pilihan != 0);

        input.close();
    }

    private static void jeda(int milidetik) {
        try {
            Thread.sleep(milidetik);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}