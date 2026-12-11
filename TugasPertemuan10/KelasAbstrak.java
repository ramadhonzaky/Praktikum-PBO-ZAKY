package TugasPraktikum10;

abstract class BukuAbstrak {
    protected String judul;
    protected String pengarang;

    public BukuAbstrak(String judul, String pengarang) {
        this.judul = judul;
        this.pengarang = pengarang;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setPengarang(String pengarang) {
        this.pengarang = pengarang;
    }

    public String getJudul() {
        return judul;
    }

    public String getPengarang() {
        return pengarang;
    }

    public abstract String tampilInfo();
}

class NovelAbstrak extends BukuAbstrak {
    private String genre;

    public NovelAbstrak(String judul, String pengarang, String genre) {
        super(judul, pengarang);
        this.genre = genre;
    }

    @Override
    public String tampilInfo() {
        return "Novel   -> Judul: " + getJudul() + ", Pengarang: " + getPengarang() + ", Genre: " + genre;
    }
}

class MajalahAbstrak extends BukuAbstrak {
    private int edisi;

    public MajalahAbstrak(String judul, String pengarang, int edisi) {
        super(judul, pengarang);
        this.edisi = edisi;
    }

    @Override
    public String tampilInfo() {
        return "Majalah -> Judul: " + getJudul() + ", Pengarang: " + getPengarang() + ", Edisi ke-" + edisi;
    }
}
