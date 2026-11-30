package TugasPertemuan8;

public class ProgramKasir {
    double hargaBarang;
    int jumlahBarang;
    double diskon; 

    public ProgramKasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
    }

    public ProgramKasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
    }

    public ProgramKasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }

    public double hitungTotalHarga() {
        double subtotal = hargaBarang * jumlahBarang;
        double potongan = subtotal * (diskon / 100.0);
        return subtotal - potongan;
    }

    public void tampilkanStruk() {
        System.out.println("Harga Satuan : Rp " + hargaBarang);
        System.out.println("Jumlah Beli  : " + jumlahBarang);
        System.out.println("Diskon       : " + diskon + "%");
        System.out.println("Total Bayar  : Rp " + hitungTotalHarga());
        System.out.println("-----------------------------------");
    }

    public static void main(String[] args) {

        ProgramKasir transaksi1 = new ProgramKasir(25000);
        System.out.println("=== Transaksi 1 (Harga Saja) ===");
        transaksi1.tampilkanStruk();

        ProgramKasir transaksi2 = new ProgramKasir(25000, 3);
        System.out.println("=== Transaksi 2 (Harga & Jumlah) ===");
        transaksi2.tampilkanStruk();

        ProgramKasir transaksi3 = new ProgramKasir(25000, 3, 10);
        System.out.println("=== Transaksi 3 (Data Lengkap) ===");
        transaksi3.tampilkanStruk();
    }
}
