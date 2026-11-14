package TugasPraktikum6;

import java.util.Arrays;
import java.util.Scanner;

class OperasiArraySatuDimensi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("a. Masukkan jumlah elemen array: ");
        int n = sc.nextInt();

        int[] data = new int[n];

        System.out.println("b. Masukkan nilai setiap elemen:");
        for (int i = 0; i < n; i++) {
            System.out.print("   Elemen indeks ke-" + i + ": ");
            data[i] = sc.nextInt();
        }

        int max = data[0], indeksMax = 0;
        int min = data[0], indeksMin = 0;

        for (int i = 1; i < n; i++) {
            if (data[i] > max) {
                max = data[i];
                indeksMax = i;
            }
            if (data[i] < min) {
                min = data[i];
                indeksMin = i;
            }
        }
        System.out.println("\nc. Nilai terbesar : " + max + " (indeks ke-" + indeksMax + ")");
        System.out.println("   Nilai terkecil : " + min + " (indeks ke-" + indeksMin + ")");

        int totalSemua = 0;
        for (int nilai : data) {
            totalSemua += nilai;
        }
        double rataRata = (double) totalSemua / n;
        System.out.println("\nd. Jumlah seluruh elemen : " + totalSemua);
        System.out.printf("   Nilai rata-rata       : %.2f\n", rataRata);

        int jumlahIndeksGanjil = 0;
        int jumlahIndeksGenap = 0;

        for (int i = 0; i < n; i++) {
            if (i % 2 != 0) {
                jumlahIndeksGanjil += data[i];
            } else {
                jumlahIndeksGenap += data[i];
            }
        }

        System.out.print("\nMasukkan NPM Anda: ");
        long npm = sc.nextLong();
        sc.nextLine(); 

        int hasilPilihan;
        if (npm % 2 == 0) {
            System.out.println("e. NPM Genap -> Jumlah elemen berindeks ganjil: " + jumlahIndeksGanjil);
            hasilPilihan = jumlahIndeksGanjil;
        } else {
            System.out.println("f. NPM Ganjil -> Jumlah elemen berindeks genap: " + jumlahIndeksGenap);
            hasilPilihan = jumlahIndeksGenap;
        }

        String statusBilangan = (hasilPilihan % 2 == 0) ? "GENAP" : "GANJIL";
        System.out.println("g. Hasil penjumlahan (" + hasilPilihan + ") bernilai: " + statusBilangan);

        Arrays.sort(data);
        System.out.println("\nh. Elemen array setelah diurutkan: " + Arrays.toString(data));
    }
}
