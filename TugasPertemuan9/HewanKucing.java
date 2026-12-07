package TugasPertemuan9;

public class HewanKucing {
    static class Hewan {
        protected String nama;

        public Hewan(String nama) {
            this.nama = nama;
        }

        public void makan() {
            System.out.println(nama + " sedang makan.");
        }
    }

    static class Kucing extends Hewan {
        public Kucing(String nama) {
            super(nama);
        }

        public String display() {
            return nama;
        }
    }

    public static void jalankan() {
        System.out.println("=== PEWARISAN CLASS HEWAN & KUCING ===");
        Kucing kucing1 = new Kucing("Mochi");
        System.out.println("Nama Hewan : " + kucing1.display());
        kucing1.makan();
    }
}