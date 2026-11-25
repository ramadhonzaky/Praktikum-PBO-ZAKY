package TugasPraktikum7;

public class KelilingPersegiPanjang {
    
    static double hitungKeliling(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        double p = 10.0;
        double l = 5.0;
        
        double keliling = hitungKeliling(p, l);
        System.out.println("Panjang: " + p);
        System.out.println("Lebar  : " + l);
        System.out.println("Keliling Persegi Panjang: " + keliling);
    }
}
