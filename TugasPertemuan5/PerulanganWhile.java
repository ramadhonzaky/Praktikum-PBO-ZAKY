package TugasPraktikum5;

public class PerulanganWhile {
    public static void main(String[] args) {
        
        int i = 0;
        System.out.println("Dengan i++ :");
        while (i++ < 3) {
            System.out.println("  i = " + i);
        }
        System.out.println("  nilai akhir i = " + i);

        int j = 0;
        System.out.println("Dengan ++j :");
        while (++j < 3) {
            System.out.println("  j = " + j);
        }
        System.out.println("  nilai akhir j = " + j);
    }
}
