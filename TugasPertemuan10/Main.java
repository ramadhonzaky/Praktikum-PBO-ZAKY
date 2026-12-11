package TugasPraktikum10;

import java.util.Scanner;

public class Main {
    public Main() {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=================================================");
            System.out.println("   MENU PRAKTIKUM PEWARISAN SIFAT OBJEK LANJUTAN ");
            System.out.println("=================================================");
            System.out.println("1. Polimorfisme Luas Bentuk");
            System.out.println("2. Interface Data Universitas Cianjur");
            System.out.println("3. Pewarisan Override Semua Properti");
            System.out.println("4. Hak Akses Protected Superclass");
            System.out.println("5. Enkapsulasi Setter dan Getter");
            System.out.println("6. Abstract Class Superclass");
            System.out.println("7. Hierarki Kelas Kendaraan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-7): ");
            pilihan = input.nextInt();
            System.out.println();

            switch (pilihan) {
                case 1:
                    jalankanPolimorfismeBentuk();
                    break;
                case 2:
                    jalankanDataUniversitas();
                    break;
                case 3:
                    jalankanPewarisanOverride();
                    break;
                case 4:
                    jalankanHakAksesProtected();
                    break;
                case 5:
                    jalankanSetterGetter();
                    break;
                case 6:
                    jalankanAbstractClass();
                    break;
                case 7:
                    jalankanHierarkiKendaraan();
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);

        input.close();
    }

    private void jalankanPolimorfismeBentuk() {
        Bentuk pp = new PersegiPanjang(10, 5);
        Bentuk bs = new BujurSangkar(4);
        Bentuk sg = new Segitiga(6, 8);
        Bentuk lk = new Lingkaran(7);

        System.out.println("--- Polimorfisme Luas Bentuk ---");
        System.out.println("Luas Persegi Panjang : " + pp.luas());
        System.out.println("Luas Bujur Sangkar   : " + bs.luas());
        System.out.println("Luas Segitiga        : " + sg.luas());
        System.out.println("Luas Lingkaran       : " + String.format("%.2f", lk.luas()));
    }

    private void jalankanDataUniversitas() {
        InfoUniversitas data = new UniversitasSuryakancana();
        data.tampilData();
    }

    private void jalankanPewarisanOverride() {
        Novel novel = new Novel("Laskar Pelangi", "Andrea Hirata", "Drama");
        Majalah majalah = new Majalah("Tempo", "Redaksi Tempo", 45);

        System.out.println("--- Pewarisan Override Semua Properti ---");
        System.out.println(novel.tampilInfo());
        System.out.println(majalah.tampilInfo());
    }

    private void jalankanHakAksesProtected() {
        NovelProtected novel = new NovelProtected("Bumi Manusia", "Pramoedya Ananta Toer", "Sejarah");
        MajalahProtected majalah = new MajalahProtected("National Geographic", "Tim Redaksi", 112);

        System.out.println("--- Hak Akses Protected Superclass ---");
        System.out.println(novel.tampilInfo());
        System.out.println(majalah.tampilInfo());
    }

    private void jalankanSetterGetter() {
        NovelEnkapsulasi novel = new NovelEnkapsulasi("Negeri 5 Menara", "Ahmad Fuadi", "Inspirasi");
        MajalahEnkapsulasi majalah = new MajalahEnkapsulasi("Bobo", "Redaksi Bobo", 10);

        novel.setJudul("Ranah 3 Warna");
        majalah.setEdisi(25);

        System.out.println("--- Enkapsulasi Setter dan Getter ---");
        System.out.println(novel.tampilInfo());
        System.out.println(majalah.tampilInfo());
    }

    private void jalankanAbstractClass() {
        BukuAbstrak novel = new NovelAbstrak("Perahu Kertas", "Dee Lestari", "Romansa");
        BukuAbstrak majalah = new MajalahAbstrak("Trubus", "Tim Trubus", 88);

        System.out.println("--- Abstract Class Superclass ---");
        System.out.println(novel.tampilInfo());
        System.out.println(majalah.tampilInfo());
    }

    private void jalankanHierarkiKendaraan() {
        Kendaraan mobil = new Mobil("Darat", "Honda Civic", "Sedan");
        Kendaraan pesawat = new Pesawat("Udara", "Airbus A320", "Komersial");
        Kendaraan kapal = new KapalLaut("Laut", "KM Dobonsolo", "Kapal Penumpang");

        mobil.informasi();
        System.out.println();
        pesawat.informasi();
        System.out.println();
        kapal.informasi();
    }

    public static void main(String[] args) {
        new Main();
    }
}
