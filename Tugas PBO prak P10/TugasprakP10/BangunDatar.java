
package TugasprakP10;
class Bentuk{
    double Luas(){
        return 0;
    }
}

class PesegiPanjang extends Bentuk{
    double panjang;
    double lebar;

    public PesegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }
    @Override
    double Luas(){
        return this.panjang * this.lebar;
    }
    
}

class BujurSangkar extends Bentuk{
    double sisi;

    public BujurSangkar(double sisi) {
        this.sisi = sisi;
    }
    @Override
    double Luas(){
        return this.sisi * this.sisi;
    }
}

class Segitiga extends Bentuk{
    double alas;
    double tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    @Override
    double Luas(){
        return 0.5 * this.alas * this.tinggi;
    }
}

class Lingkaran extends Bentuk{
    double r;

    public Lingkaran(double r) {
        this.r = r;
    }
    @Override
    double Luas(){
        return 3.14 * this.r * this.r;
    }
}

public class BangunDatar {
    public static void main(String[] args) {
        //soal no 1
        PesegiPanjang pj = new PesegiPanjang(5, 6);
        System.out.println("Luas Persegi Panjang adalah : " + pj.Luas());
        BujurSangkar bs = new BujurSangkar(5);
        System.out.println("Luas Bujur Sangkar adalah : " + bs.Luas());
        Segitiga s = new Segitiga(6, 7);
        System.out.println("Luas Segitiga adalah : " + s.Luas());
        Lingkaran l = new Lingkaran(9);
        System.out.println("Luas Lingkaran adalah : " + l.Luas());
    }
}
