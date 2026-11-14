package TugasPraktikum6;

import java.util.Scanner;

class DaftarNilaiMahasiswa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = Integer.parseInt(sc.nextLine().trim());

        String[] nama = new String[jumlah];
        int[] nilai = new int[jumlah];
        String[] status = new String[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nData Mahasiswa ke-" + (i + 1));
            System.out.print("Nama  : ");
            nama[i] = sc.nextLine();

            System.out.print("Nilai : ");
            nilai[i] = Integer.parseInt(sc.nextLine().trim());

            if (nilai[i] <= 50) {
                status[i] = "Tidak Lulus";
            } else {
                status[i] = "Lulus";
            }
        }

        System.out.println("\n                Daftar Nilai Mahasiswa");
        System.out.println("--------------------------------------------------------");
        System.out.printf("%-6s %-22s %-10s %-15s\n", "No", "Nama", "Nilai", "Status");
        System.out.println("--------------------------------------------------------");

        for (int i = 0; i < jumlah; i++) {
            System.out.printf("%-6d %-22s %-10d %-15s\n", (i + 1), nama[i], nilai[i], status[i]);
        }
        System.out.println("--------------------------------------------------------");
    }
}
