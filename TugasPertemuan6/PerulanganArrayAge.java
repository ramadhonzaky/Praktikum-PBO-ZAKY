package TugasPraktikum6;

class PerulanganArrayAge {
    public static void main(String[] args) {
        int[] age = {12, 4, 5, 2, 6};

        System.out.println("1. Menampilkan array menggunakan For Loop biasa:");
        for (int i = 0; i < age.length; i++) {
            System.out.println("   Indeks ke-" + i + " = " + age[i]);
        }

        System.out.println("\n2. Menampilkan array menggunakan For-Each Loop:");
        for (int nilai : age) {
            System.out.println("   Nilai = " + nilai);
        }
    }
}