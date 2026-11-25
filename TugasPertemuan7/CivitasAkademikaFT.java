package TugasPraktikum7;

class Civitas {
    String nama;
    String status;

    public Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    public void tampilkanInfo() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status + " Fakultas Teknik");
        System.out.println("-----------------------------------");
    }
}

class Dosen extends Civitas {
    public Dosen(String nama) {
        super(nama, "Dosen");
    }
}

class Mahasiswa extends Civitas {
    public Mahasiswa(String nama) {
        super(nama, "Mahasiswa");
    }
}

class Staff extends Civitas {
    public Staff(String nama) {
        super(nama, "Staff");
    }
}

public class CivitasAkademikaFT {
    public static void main(String[] args) {
        Dosen dsn = new Dosen("Dr. Muhammad Zaky, M.T.");
        Mahasiswa mhs = new Mahasiswa("Pratama Arhan");
        Staff stf = new Staff("Widia, S.Kom.");

        dsn.tampilkanInfo();
        mhs.tampilkanInfo();
        stf.tampilkanInfo();
    }
}
