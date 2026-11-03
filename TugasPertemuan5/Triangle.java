package TugasPraktikum5;

public class Triangle {

    static String ulang(char c, int jumlah) {
        String s = "";
        for (int i = 0; i < jumlah; i++) {
            s += c;
        }
        return s;
    }

    static String tengah(String isi, int lebar) {
        int kiri = (lebar - isi.length()) / 2;
        int kanan = lebar - isi.length() - kiri;
        return ulang(' ', kiri) + isi + ulang(' ', kanan);
    }

    public static void main(String[] args) {
        int lebar = 25;

        System.out.println(tengah("Half Triangle", lebar)
                         + tengah("Full Triangle", lebar));

        for (int baris = 1; baris <= 5; baris++) {
            
            String half = ulang('*', 2 * baris - 1);

            int k = (baris <= 3) ? baris : 6 - baris;
            String full = ulang('*', 2 * k - 1);

            System.out.println(tengah(half, lebar) + tengah(full, lebar));
        }
    }
}