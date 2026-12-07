package TugasPertemuan9;

public class ProdukDasar {
    static class Produk {
        protected String judul;
        protected String penulis;

        public Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }

        public String getInfoProduk() {
            return "Judul: " + judul + " | Penulis: " + penulis;
        }
    }

    static class Komik extends Produk {
        public Komik(String judul, String penulis) {
            super(judul, penulis);
        }

        @Override
        public String getInfoProduk() {
            return "Komik -> " + super.getInfoProduk();
        }
    }

    static class Games extends Produk {
        public Games(String judul, String penulis) {
            super(judul, penulis);
        }

        @Override
        public String getInfoProduk() {
            return "Games -> " + super.getInfoProduk();
        }
    }

    public static void jalankan() {
        System.out.println("=== PEWARISAN CLASS PRODUK (KOMIK & GAMES) ===");
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games game = new Games("Uncharted", "Neil Druckmann");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}
