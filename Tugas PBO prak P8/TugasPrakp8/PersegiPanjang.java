
package TugasPrakp8;

public class PersegiPanjang {
    double panjang;
    double lebar;

    PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    double hitungLuas() {
        return panjang * lebar;
    }
}

class BidangHitam {

    // Objek PersegiPanjang digunakan sebagai parameter
    double hitungLuasHitam(PersegiPanjang luar, PersegiPanjang dalam){
        return luar.hitungLuas() - dalam.hitungLuas();
    }
}


