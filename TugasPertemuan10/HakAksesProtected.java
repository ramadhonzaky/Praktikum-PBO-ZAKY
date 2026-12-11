package TugasPraktikum10;

class BukuProtected {
    protected String judul;
    protected String pengarang;

    public BukuProtected(String judul, String pengarang) {
        this.judul = judul;
        this.pengarang = pengarang;
    }

    public String tampilInfo() {
        return "Judul: " + judul + ", Pengarang: " + pengarang;
    }
}

class NovelProtected extends BukuProtected {
    private String genre;

    public NovelProtected(String judul, String pengarang, String genre) {
        super(judul, pengarang);
        this.genre = genre;
    }

    @Override
    public String tampilInfo() {
        return "Novel   -> Judul: " + judul + ", Pengarang: " + pengarang + ", Genre: " + genre;
    }
}

class MajalahProtected extends BukuProtected {
    private int edisi;

    public MajalahProtected(String judul, String pengarang, int edisi) {
        super(judul, pengarang);
        this.edisi = edisi;
    }

    @Override
    public String tampilInfo() {
        return "Majalah -> Judul: " + judul + ", Pengarang: " + pengarang + ", Edisi ke-" + edisi;
    }
}
