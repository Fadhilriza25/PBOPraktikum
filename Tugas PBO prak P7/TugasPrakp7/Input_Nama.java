
package TugasPrakp7;

public class Input_Nama {
    String nama, npm, kelas;

    public Input_Nama(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }
    
    void Tampilkan(){
        System.out.println("Nama anda : " + this.nama);
        System.out.println("NPM anda : " + this.npm);
        System.out.println("Kelas anda : " + this.kelas);
    }
}
