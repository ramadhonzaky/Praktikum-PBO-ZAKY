package TugasPraktikum7;

class SumpahPemuda {
    
    public SumpahPemuda() {
        System.out.println("Kami putra dan putri Indonesia,");
    }

   
    public void tampilkanIsiSumpah() {
        System.out.println("1. Mengaku bertumpah darah yang satu, tanah air Indonesia.");
        System.out.println("2. Mengaku berbangsa yang satu, bangsa Indonesia.");
        System.out.println("3. Menjunjung bahasa persatuan, bahasa Indonesia.");
    }
}

public class TeksSumpahPemuda {
    public static void main(String[] args) {
   
        SumpahPemuda sp = new SumpahPemuda();
   
        sp.tampilkanIsiSumpah();
    }
}
