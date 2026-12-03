
package TugasPrakp8;

public class Faktorial {
    int angka;
    

    public Faktorial(int angka) {
        this.angka = angka;
    }
    int Perhitungan(){
        int hasil = 1;
        for (int i = 1; i <= angka; i++) {
            hasil*=i;
        }
        return hasil;
    }
}
