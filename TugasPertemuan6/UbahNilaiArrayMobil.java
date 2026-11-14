package TugasPraktikum6;

class UbahNilaiArrayMobil {
    public static void main(String[] args) {
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        System.out.println("Nilai awal indeks ke-1 (" + mobil[1] + ")");

        mobil[1] = "Honda";

        System.out.println("Nilai indeks ke-1 setelah diubah: " + mobil[1]);

        System.out.print("Isi seluruh array mobil: ");
        for (int i = 0; i < mobil.length; i++) {
            System.out.print(mobil[i] + (i < mobil.length - 1 ? ", " : ""));
        }
        System.out.println();
    }
}
