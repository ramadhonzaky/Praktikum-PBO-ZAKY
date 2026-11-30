package TugasPertemuan8;

import java.util.Scanner;

public class NilaiFaktorial {
    
    public long hitungFaktorial(int n) {
        long hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        NilaiFaktorial obj = new NilaiFaktorial();

        System.out.print("Masukkan bilangan bulat positif: ");
        int angka = input.nextInt();

        if (angka < 0) {
            System.out.println("Faktorial tidak terdefinisi untuk bilangan negatif.");
        } else {
            System.out.println("Nilai dari " + angka + "! adalah: " + obj.hitungFaktorial(angka));
        }
        input.close();
    }
}
