
package TugasPrakp8;

public class Main {
    public static void main(String[] args) {
        //soal no 1
        Faktorial f = new Faktorial(5);
        System.out.println("Hasil faktorial : " + f.Perhitungan());
        
        System.out.println("");
        //soal no 2
        Pangkat p = new Pangkat(2, 4);
        System.out.println("Hasil perpangkatan : " + p.perhitunganPangkat());
        
        System.out.println("");
        //soal no 3
        KonversiBiner kb = new KonversiBiner(10);
        System.out.println("Hasil Konversi : " + kb.ubahKeBiner());
        
        System.out.println("");
        //soal no 4
        Kasir k1 = new Kasir(10000);
        Kasir k2 = new Kasir(10000, 10);
        Kasir k3 = new Kasir(10000, 10, 25);
        k1.tampil();
        System.out.println("");
        k2.tampil();
        System.out.println("");
        k3.tampil();
        
         System.out.println("");
        //soal no 5
        PersegiPanjang p1 = new PersegiPanjang(10, 5);
        PersegiPanjang p2 = new PersegiPanjang(4, 8);
        BidangHitam b = new BidangHitam();
        System.out.println("Luas Persigi Panjang bidang hitam : " + b.hitungLuasHitam(p1, p2));
        
         System.out.println("");
        //soal no 6
        Nilai n = new Nilai(80, 100, 70, 90);
        NilaiRata objek = new NilaiRata();
        NilaiRata hasil = objek.ambilNilai(n);

        System.out.println("Jumlah nilai: " + n.jumlah);
        System.out.println("Rata-rata: " + hasil.ratarata);
        
        System.out.println("");
        //soal no 7
        int[] angka = {6, 0, 0, 0, 0};
        BarisAngka o = new BarisAngka();

        System.out.println("Sebelum diproses:");
        o.tampilkanBarisan(angka);

        o.hitungBarisan(angka);

        System.out.println("\nSetelah diproses:");
        o.tampilkanBarisan(angka);    
        
    }
}
