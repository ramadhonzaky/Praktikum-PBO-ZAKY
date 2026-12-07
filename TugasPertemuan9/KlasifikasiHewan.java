package TugasPertemuan9;

public class KlasifikasiHewan {
    static class Hewan {
        protected String jenisKaki;
        protected String contoh;

        public Hewan(String jenisKaki, String contoh) {
            this.jenisKaki = jenisKaki;
            this.contoh = contoh;
        }

        public void tampilJenis() {
            System.out.println("- " + jenisKaki);
        }

        public void tampilContoh() {
            System.out.println("- " + jenisKaki + ": " + contoh);
        }
    }

    static class HewanBerkakiDua extends Hewan {
        public HewanBerkakiDua() {
            super("hewan berkaki dua", "kangguru, ayam, bebek, dll");
        }
    }

    static class HewanBerkakiEnam extends Hewan {
        public HewanBerkakiEnam() {
            super("hewan berkaki enam", "capung, nyamuk, kupu-kupu, dll");
        }
    }

    static class HewanBerkakiEmpat extends Hewan {
        public HewanBerkakiEmpat() {
            super("hewan berkaki empat", "kucing, anjing, kuda, dll");
        }
    }

    static class HewanBerkakiDelapan extends Hewan {
        public HewanBerkakiDelapan() {
            super("hewan berkaki delapan", "kepiting, belalang, laba-laba, dll");
        }
    }

    public static void jalankan() {
        System.out.println("=== KLASIFIKASI HEWAN BERDASARKAN JUMLAH KAKI ===");
        Hewan[] daftarHewan = {
            new HewanBerkakiDua(),
            new HewanBerkakiEnam(),
            new HewanBerkakiEmpat(),
            new HewanBerkakiDelapan()
        };

        System.out.println("Macam-macam hewan:");
        for (Hewan h : daftarHewan) {
            h.tampilJenis();
        }

        System.out.println("Contoh hewan:");
        for (Hewan h : daftarHewan) {
            h.tampilContoh();
        }
    }
}
