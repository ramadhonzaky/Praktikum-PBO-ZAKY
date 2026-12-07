package TugasPertemuan9;

public class VolumeKubus {
    static class Kubus {
        private double sisi;

        public Kubus(double sisi) {
            this.sisi = sisi;
        }

        public double getSisi() {
            return sisi;
        }

        public void setSisi(double sisi) {
            this.sisi = sisi;
        }

        public double hitungVolume() {
            return sisi * sisi * sisi;
        }
    }

    public static void jalankan() {
        System.out.println("=== MENGHITUNG VOLUME KUBUS (PRIVATE & PUBLIC) ===");
        Kubus kbs = new Kubus(5);
        System.out.println("Panjang Sisi : " + kbs.getSisi());
        System.out.println("Volume Kubus : " + kbs.hitungVolume());
    }
}