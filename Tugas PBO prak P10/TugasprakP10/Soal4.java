
package TugasprakP10;

class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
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
        System.out.println("Judul Komik    : " + super.judul);
        System.out.println("Penulis Komik  : " + super. penulis);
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
        System.out.println("Judul Komik   : " + super.judul);
        System.out.println("Penulis Komik : " + super. penulis);
        System.out.println("Waktu Main    : " + this.waktuMain);
    }
}

public class Soal4{
    public static void main(String[] args) {
        Komik k = new Komik("Jaja Explore", "Edi", 12);
        k.getInfoProduk();
        System.out.println("");
        Games g = new Games("Menkrep", "Elon Musk", "3 Jam");
        g.getInfoProduk();
    }
}



