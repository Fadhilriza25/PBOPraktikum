
package TugasPrakp8;

public class Kasir {
    double hargaBarang;
    int jumlah;
    double diskon;

    public Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
    }
    public Kasir(double hargaBarang, int jumlah) {
        this.hargaBarang = hargaBarang;
        this.jumlah = jumlah;
    }
    public Kasir(double hargaBarang, int jumlah, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }
    
    double totalBayar(){
        double subtotal = this.hargaBarang * this.jumlah;
        double jdiskon = subtotal * this.diskon/100;
        
        return subtotal - jdiskon;
    }
    
    void tampil(){
        System.out.println("Harga barang  : " + this.hargaBarang);
        System.out.println("Jumlah barang : " + this.jumlah);
        System.out.println("diskon        : " + this.diskon);
        System.out.println("Harga barang  : " + totalBayar());
    }
    
    
}
