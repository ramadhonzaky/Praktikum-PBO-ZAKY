package TugasPraktikum6;

class VariasiArrayInteger {
    public static void main(String[] args) {
        
        int[] arrayVariasi1 = new int[3];
        arrayVariasi1[0] = 10;
        arrayVariasi1[1] = 20;
        arrayVariasi1[2] = 30;

        int[] arrayVariasi2 = {40, 50, 60, 70};

        int arrayVariasi3[] = new int[]{80, 90, 100};

        System.out.print("Variasi 1: ");
        for (int angka : arrayVariasi1) {
            System.out.print(angka + " ");
        }

        System.out.print("\nVariasi 2: ");
        for (int angka : arrayVariasi2) {
            System.out.print(angka + " ");
        }

        System.out.print("\nVariasi 3: ");
        for (int angka : arrayVariasi3) {
            System.out.print(angka + " ");
        }
        System.out.println();
    }
}
