package TugasPertemuan9;

public class ProdukLanjutan {
    static class Produk {
        protected String judul;
        protected String penulis;

        public Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }

        public String getInfoProduk() {
            return judul + " | Penulis: " + penulis;
        }
    }

    static class Komik extends Produk {
        private int jumlahHalaman;

        public Komik(int jumlahHalaman, String judul, String penulis) {
            super(judul, penulis);
            this.jumlahHalaman = jumlahHalaman;
        }

        @Override
        public String getInfoProduk() {
            return "Komik : " + super.getInfoProduk() + " - " + jumlahHalaman + " Halaman.";
        }
    }

    static class Games extends Produk {
        private int waktuMain;

        public Games(int waktuMain, String judul, String penulis) {
            super(judul, penulis);
            this.waktuMain = waktuMain;
        }

        @Override
        public String getInfoProduk() {
            return "Games : " + super.getInfoProduk() + " ~ " + waktuMain + " Jam.";
        }
    }

    public static void jalankan() {
        System.out.println("=== PRODUK LANJUTAN (HALAMAN & WAKTU MAIN) ===");
        Komik komik = new Komik(100, "Naruto", "Masashi Kishimoto");
        Games game = new Games(50, "Uncharted", "Neil Druckmann");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}