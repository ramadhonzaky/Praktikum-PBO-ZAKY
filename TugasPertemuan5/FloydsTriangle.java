package TugasPraktikum5;

import java.util.Scanner;

public class FloydsTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan banyak baris : ");
        int n = input.nextInt();

        int angka = 1;
        for (int baris = 1; baris <= n; baris++) {
            for (int kolom = 1; kolom <= baris; kolom++) {
                System.out.printf("%2d ", angka);
                angka++;
            }
            System.out.println();
        }
    }
}
