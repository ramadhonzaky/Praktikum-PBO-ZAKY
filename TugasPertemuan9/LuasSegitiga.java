package TugasPertemuan9;

public class LuasSegitiga {
    static class BangunDatar {
        protected double alas;
        protected double tinggi;

        public BangunDatar(double alas, double tinggi) {
            this.alas = alas;
            this.tinggi = tinggi;
        }
    }

    static class Segitiga extends BangunDatar {
        public Segitiga(double alas, double tinggi) {
            super(alas, tinggi);
        }

        public double hitungLuas() {
            return 0.5 * alas * tinggi;
        }

        public void tampilInfo() {
            System.out.println("Alas Segitiga   : " + alas);
            System.out.println("Tinggi Segitiga : " + tinggi);
            System.out.println("Luas Segitiga   : " + hitungLuas());
        }
    }

    public static void jalankan() {
        System.out.println("=== MENGHITUNG LUAS SEGITIGA (PROTECTED) ===");
        Segitiga sgt = new Segitiga(10, 8);
        sgt.tampilInfo();
    }
}
