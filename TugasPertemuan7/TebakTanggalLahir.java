package TugasPraktikum7;

public class TebakTanggalLahir {
    
    static int tebakLahir(int bulan, int tanggal) {
        int langkah1 = bulan * 5;
        int langkah2 = langkah1 + 6;
        int langkah3 = langkah2 * 4;
        int langkah4 = langkah3 + 9;
        int langkah5 = langkah4 * 5;
        int langkah6 = langkah5 + tanggal;
        int hasilAkhir = langkah6 - 165;
        
        return hasilAkhir;
    }

    public static void main(String[] args) {
        int bulanLahir = 10;   
        int tanggalLahir = 16;
        
        int hasil = tebakLahir(bulanLahir, tanggalLahir);
        System.out.println("Hasil akhir tebakan (Bulan & Tanggal): " + hasil);
    }
}
