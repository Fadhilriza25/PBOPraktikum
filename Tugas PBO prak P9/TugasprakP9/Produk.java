
package TugasprakP9;

public class Produk {
    String judul;
    String penulis;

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
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }
    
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
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }
    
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




