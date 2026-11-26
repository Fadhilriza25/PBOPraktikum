
package TugasPrakp7;

public class Main {
    public static void main(String[] args) {
        System.out.println("No 1");
        MekanismeClass mc = new MekanismeClass("Fadhil", "5520125050", "Informatika");
        mc.Belajar();
        
        System.out.println("\nNo 2");
        PersegiPanjang pp = new PersegiPanjang(3, 5);
        System.out.println("Keliling Persegi Panjang : " + pp.Keliling());
        
        System.out.println("\nNo 3");
        TebakTahun t = new TebakTahun();
        System.out.println("Hasil : " + t.tebakTahun(1, 14));
        
        System.out.println("\nNo 4");
        SumpahPemuda sp = new SumpahPemuda();
        sp.Lanjutan();
        
        System.out.println("\nNo 5");
        ProgramRekrusif pr = new ProgramRekrusif();
        pr.angka = 5;
        pr.hasil = pr.Faktorial(pr.angka);
        pr.Tampil();
        
        System.out.println("\nNo 6");
        Dosen d = new Dosen("Jaja", "5501");
        Mahasiswa m = new Mahasiswa("Edi", "5502");
        Staff s = new Staff("Yudi", "5503");
        d.TampilDosen();
        m.TampilMhs();
        s.TampilStaff();
        
        System.out.println("\nNo 7");
        Input_Nama in = new Input_Nama("Fadhil", "5520125050", "IF B 25");
        in.Tampilkan();
        
    }
    
    
}
