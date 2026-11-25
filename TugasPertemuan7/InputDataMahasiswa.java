package TugasPraktikum7;

import java.util.Scanner;

class DataMahasiswa {
    String nama;
    String npm;
    String kelas;

    public void setData(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    public void tampilkanData() {
        System.out.println("\n=== DATA MAHASISWA ===");
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class InputDataMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DataMahasiswa mhs = new DataMahasiswa();

        System.out.print("Masukkan Nama  : ");
        String nama = input.nextLine();

        System.out.print("Masukkan NPM   : ");
        String npm = input.nextLine();

        System.out.print("Masukkan Kelas : ");
        String kelas = input.nextLine();

        mhs.setData(nama, npm, kelas);
        mhs.tampilkanData();
        
        input.close();
    }
}
