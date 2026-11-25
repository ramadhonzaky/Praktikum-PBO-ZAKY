package TugasPraktikum7;


class Mobil {
    String merk;

    void nyalakanMesin() {
        System.out.println("Mesin mobil " + merk + " menyala!");
    }
}

public class InstansiasiObjek {
    public static void main(String[] args) {
        
        Mobil mobilSaya = new Mobil(); 
        
        mobilSaya.merk = "Toyota";
        mobilSaya.nyalakanMesin();
    }
}