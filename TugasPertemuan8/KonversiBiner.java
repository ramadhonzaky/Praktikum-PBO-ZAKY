package TugasPertemuan8;

import java.util.Scanner;

public class KonversiBiner {

    public String keBiner(int desimal) {
        if (desimal == 0) return "0";
        
        StringBuilder biner = new StringBuilder();
        int temp = Math.abs(desimal);
        
        while (temp > 0) {
            biner.insert(0, temp % 2);
            temp /= 2;
        }
        
        if (desimal < 0) {
            biner.insert(0, "-");
        }
        return biner.toString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        KonversiBiner konverter = new KonversiBiner();

        System.out.print("Masukkan bilangan bulat (desimal): ");
        int angka = input.nextInt();

        System.out.println("Bentuk biner dari " + angka + " adalah: " + konverter.keBiner(angka));
        input.close();
    }
}
