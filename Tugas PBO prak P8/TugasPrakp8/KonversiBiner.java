
package TugasPrakp8;

public class KonversiBiner {
   int angka;

    public KonversiBiner(int angka) {
        this.angka = angka;
    }
   
    String ubahKeBiner() {
        if (angka == 0) {
            return "0";
        }

        String biner = "";

        while (angka > 0) {
            int sisa = angka % 2;

            biner = sisa + biner;

            angka = angka / 2;
        }

        return biner;
    }
}
