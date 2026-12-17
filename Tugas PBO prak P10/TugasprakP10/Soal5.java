
package TugasprakP10;

class Produk {
    private String judul;
    private String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }
    
    
    void getInfoProduk() {
        System.out.println("Judul Komik   : " + judul);
        System.out.println("Penulis Komik : " + penulis);
    }
}

class Komik extends Produk {
    int jumlahHalaman;
   
    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }
    

    @Override
    void getInfoProduk() {
        System.out.println("Judul Komik    : " + super.getJudul());
        System.out.println("Penulis Komik  : " + super.getPenulis());
        System.out.println("Jumlah Halaman : " + this.jumlahHalaman);
    }
}

class Games extends Produk {
    String waktuMain;
    
    public Games(String judul, String penulis, String waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    void getInfoProduk() {
        System.out.println("Judul Komik   : " + super.getJudul());
        System.out.println("Penulis Komik : " + super.getPenulis());
        System.out.println("Waktu Main    : " + this.waktuMain);
    }
}

public class Soal5{
    public static void main(String[] args) {
        Komik k = new Komik("Edi Explore", "Edi", 12);
        k.getInfoProduk();
        System.out.println("");
        Games g = new Games("Menkrep", "Elon Musk", "3 Jam");
        g.getInfoProduk();
    }
}


