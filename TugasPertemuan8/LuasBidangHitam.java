package TugasPertemuan8;

class PersegiPanjang {
    double panjang;
    double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double hitungLuas() {
        return panjang * lebar;
    }
}

public class LuasBidangHitam {

    public double hitungLuasArsir(PersegiPanjang bidangLuar, PersegiPanjang bidangDalam) {
        return bidangLuar.hitungLuas() - bidangDalam.hitungLuas();
    }

    public static void main(String[] args) {
        PersegiPanjang kotakBesar = new PersegiPanjang(10, 5);
        PersegiPanjang kotakPutih = new PersegiPanjang(8, 4);

        LuasBidangHitam kalkulator = new LuasBidangHitam();
        double luasHitam = kalkulator.hitungLuasArsir(kotakBesar, kotakPutih);

        System.out.println("Luas Bidang Luar  : " + kotakBesar.hitungLuas());
        System.out.println("Luas Bidang Putih : " + kotakPutih.hitungLuas());
        System.out.println("Luas Bidang Hitam : " + luasHitam);
    }
}
