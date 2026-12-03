
package TugasPrakp8;

class Nilai {
    int jumlah;
    double[] nilai;

    public Nilai(double... nilai) {
        this.jumlah = nilai.length;
        this.nilai = nilai;
    }
}

public class NilaiRata {
   double ratarata;

    NilaiRata ambilNilai(Nilai n) {
        double hasil = 0;

        for (int i = 0; i < n.jumlah; i++) {
            hasil += n.nilai[i];
        }

        NilaiRata rata = new NilaiRata();
        rata.ratarata = hasil / n.jumlah;

        return rata;
    }
}
