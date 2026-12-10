
package TugasprakP9;

public class Main {
    public static void main(String[] args) {
        System.out.println("Soal no1");
        System.out.println("Macam-macam hewan:");

        System.out.println("- Hewan berkaki dua");
        System.out.println("- Hewan berkaki enam");
        System.out.println("- Hewan berkaki empat");
        System.out.println("- Hewan berkaki delapan");

        System.out.println("\nContoh hewan:");

        new HewanDuaKaki("Kangguru, ayam, bebek, ").tampilkan();
        new HewanEnamKaki("Semut, nyamuk, kupu-kupu, dll").tampilkan();
        new HewanEmpatKaki("Kucing, anjing, kuda, dll").tampilkan();
        new HewanDelapanKaki("Kepiting, kalajengking, laba-laba, dll").tampilkan();
        
        System.out.println("\nSoal no2");
        HitungSegitiga segitiga = new HitungSegitiga(10, 8);
        System.out.println("Menghitung Luas Segitiga");
        System.out.println("Alas   : " + segitiga.alas);
        System.out.println("Tinggi : " + segitiga.tinggi);
        System.out.println("Luas   : " + segitiga.luas());
        
        System.out.println("\nSoal no3");
        HitungKubus kubus = new HitungKubus(8);
        System.out.println("Menghitung Volume Kubus");
        System.out.println("Sisi : " + kubus.getSisi());
        System.out.println("Volume Kubus : " + kubus.HitungVolume());
        
        System.out.println("\nSoal no4");
        Kucing k = new Kucing("Jaja");
        k.makan();
        k.display();
        
        System.out.println("\nSoal no5");
        Komik k1 = new Komik("Jajaman", "Edi Jarwo");
        k1.getInfoProduk();
        Games g1 = new Games("Minecraft", "Steve");
        g1.getInfoProduk();
        
        System.out.println("\nSoal no6");
        Komik k2 = new Komik("Jajaman", "Edi Jarwo", 14);
        k2.getInfoProduk();
        Games g2 = new Games("Minecraft", "Steve", "3 jam");
        g2.getInfoProduk();
        
    }
}
