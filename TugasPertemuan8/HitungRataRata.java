package TugasPertemuan8;

class HasilRataRata {
    double total;
    int banyakData;
    double rataRata;

    public HasilRataRata(double total, int banyakData, double rataRata) {
        this.total = total;
        this.banyakData = banyakData;
        this.rataRata = rataRata;
    }

    public void cetakHasil() {
        System.out.println("Banyak Data : " + banyakData);
        System.out.println("Total Nilai : " + total);
        System.out.println("Rata-Rata   : " + rataRata);
    }
}

public class HitungRataRata {
    double[] kumpulanNilai;

    public HitungRataRata(double... nilai) {
        this.kumpulanNilai = nilai;
    }

    public HasilRataRata prosesRataRata() {
        double sum = 0;
        for (double n : kumpulanNilai) {
            sum += n;
        }
        double avg = (kumpulanNilai.length > 0) ? (sum / kumpulanNilai.length) : 0;
        
        return new HasilRataRata(sum, kumpulanNilai.length, avg);
    }

    public static void main(String[] args) {

        HitungRataRata dataNilai = new HitungRataRata(80, 90, 75, 85, 95);

        HasilRataRata hasil = dataNilai.prosesRataRata();
        hasil.cetakHasil();
    }
}
