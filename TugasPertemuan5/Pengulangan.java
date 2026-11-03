package TugasPraktikum5;

import java.util.Scanner;

public class Pengulangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan ke-1 : ");
        int bilangan = input.nextInt();
        int terbesar = bilangan;   
        int terkecil = bilangan;

        for (int i = 2; i <= 10; i++) {
            System.out.print("Masukkan bilangan ke-" + i + " : ");
            bilangan = input.nextInt();

            if (bilangan > terbesar) terbesar = bilangan;
            if (bilangan < terkecil) terkecil = bilangan;
        }

        System.out.println("Bilangan terbesar : " + terbesar);
        System.out.println("Bilangan terkecil : " + terkecil);
    }
}