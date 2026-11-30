package TugasPertemuan8;

class SukuBarisan {
    int nilai;

    public SukuBarisan(int nilaiAwal) {
        this.nilai = nilaiAwal;
    }
}

public class BarisanAngka {

    
    public void gandakanNilai(SukuBarisan suku) {
        suku.nilai = suku.nilai * 2;
    }

    public static void main(String[] args) {
        BarisanAngka program = new BarisanAngka();
        SukuBarisan angka = new SukuBarisan(6); 

        System.out.print("Barisan angka: {");
        for (int i = 0; i < 5; i++) {
            System.out.print(angka.nilai);
            if (i < 4) {
                System.out.print(", ");
            }
            
            program.gandakanNilai(angka);
        }
        System.out.println("}");
    }
}
