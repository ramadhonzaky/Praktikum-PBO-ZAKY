package TugasPraktikum6;

import java.util.InputMismatchException;
import java.util.Scanner;

class RataRataExceptionHandling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlah = 0;

        while (true) {
            try {
                System.out.print("Masukkan jumlah bilangan yang akan dirata-ratakan: ");
                jumlah = sc.nextInt();
                if (jumlah <= 0) {
                    System.out.println("Error: Jumlah bilangan harus lebih dari 0!");
                    continue;
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa bilangan bulat! Coba lagi.");
                sc.nextLine();
            }
        }

        double[] bilangan = new double[jumlah];
        double total = 0;

        for (int i = 0; i < jumlah; i++) {
            while (true) {
                try {
                    System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");
                    bilangan[i] = sc.nextDouble();
                    total += bilangan[i];
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Error: Input bukan bilangan! Masukkan angka yang valid.");
                    sc.nextLine();
                }
            }
        }
        sc.nextLine(); 

        double rataRata = total / jumlah;
        System.out.println("\nTotal penjumlahan : " + total);
        System.out.printf("Nilai rata-rata   : %.2f\n", rataRata);
    }
}
