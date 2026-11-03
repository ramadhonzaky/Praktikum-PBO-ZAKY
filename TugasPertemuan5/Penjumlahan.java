package TugasPraktikum5;

import java.util.Scanner;

public class Penjumlahan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Jumlah bilangan yang akan dimasukkan : ");
        int n = input.nextInt();

        double total = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Bilangan ke-" + i + " : ");
            total += input.nextDouble();
        }

        System.out.println("Total jumlah : " + total);
        if (n > 0) {
            System.out.println("Rata-rata    : " + (total / n));
        }
    }
}
