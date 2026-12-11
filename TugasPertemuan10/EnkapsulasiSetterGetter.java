package TugasPraktikum10;

class BukuEnkapsulasi {
    protected String judul;
    protected String pengarang;

    public BukuEnkapsulasi(String judul, String pengarang) {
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

    public String tampilInfo() {
        return "Judul: " + judul + ", Pengarang: " + pengarang;
    }
}

class NovelEnkapsulasi extends BukuEnkapsulasi {
    private String genre;

    public NovelEnkapsulasi(String judul, String pengarang, String genre) {
        super(judul, pengarang);
        this.genre = genre;
    }

    @Override
    public String tampilInfo() {
        return "Novel   -> Judul: " + getJudul() + ", Pengarang: " + getPengarang() + ", Genre: " + genre;
    }
}

class MajalahEnkapsulasi extends BukuEnkapsulasi {
    private int edisi;

    public MajalahEnkapsulasi(String judul, String pengarang, int edisi) {
        super(judul, pengarang);
        this.edisi = edisi;
    }

    public void setEdisi(int edisi) {
        this.edisi = edisi;
    }

    @Override
    public String tampilInfo() {
        return "Majalah -> Judul: " + getJudul() + ", Pengarang: " + getPengarang() + ", Edisi ke-" + edisi;
    }
}
