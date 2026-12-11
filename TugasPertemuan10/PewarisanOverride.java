package TugasPraktikum10;

class Buku {
    public String judul;
    public String pengarang;

    public Buku(String judul, String pengarang) {
        this.judul = judul;
        this.pengarang = pengarang;
    }

    public String tampilInfo() {
        return "Judul: " + judul + ", Pengarang: " + pengarang;
    }
}

class Novel extends Buku {
    public String genre;

    public Novel(String judul, String pengarang, String genre) {
        super(judul, pengarang);
        this.genre = genre;
    }

    @Override
    public String tampilInfo() {
        return "Novel   -> Judul: " + judul + ", Pengarang: " + pengarang + ", Genre: " + genre;
    }
}

class Majalah extends Buku {
    public int edisi;

    public Majalah(String judul, String pengarang, int edisi) {
        super(judul, pengarang);
        this.edisi = edisi;
    }

    @Override
    public String tampilInfo() {
        return "Majalah -> Judul: " + judul + ", Pengarang: " + pengarang + ", Edisi ke-" + edisi;
    }
}
