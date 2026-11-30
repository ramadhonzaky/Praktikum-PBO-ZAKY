package TugasPertemuan8;

import java.util.Scanner;

public class NilaiBerpangkat {
    int basis;
    int pangkat;

    public NilaiBerpangkat(int basis, int pangkat) {
        this.basis = basis;
        this.pangkat = pangkat;
    }

    public double hitungPangkat() {
        double hasil = 1;
        int eksponenPositif = Math.abs(pangkat);
        
        for (int i = 0; i < eksponenPositif; i++) {
            hasil *= basis;
        }
        
        return (pangkat < 0) ? (1.0 / hasil) : hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pokok (basis): ");
        int b = input.nextInt();
        System.out.print("Masukkan nilai pangkat: ");
        int p = input.nextInt();

        NilaiBerpangkat obj = new NilaiBerpangkat(b, p);
        System.out.println("Hasil " + b + " pangkat " + p + " = " + obj.hitungPangkat());
        input.close();
    }
}
