
package TugasprakP10;

public interface Universitas {
    void dataUniv();
}

class Suryakancana implements Universitas{
    String nama, alamat, telepon, provinsi, negara;

    @Override
    public void dataUniv(){
        System.out.println("Nama Universitas : " + this.nama); 
        System.out.println("Alamat           : " + this.alamat); 
        System.out.println("Telepon          : " + this.telepon); 
        System.out.println("Provinsi         : " + this.provinsi); 
        System.out.println("Negara           : " + this.negara); 
    }
}

class univ{
    public static void main(String[] args) {
        //soal no 2
        Suryakancana u = new Suryakancana();
        u.nama = "Universitas Suryakancana";
        u.alamat = "Pasir Gede";
        u.telepon = "08123-3210-3123";
        u.provinsi = "Jawa Barat";
        u.negara = "Indonesia";
        
        u.dataUniv();
    }
}
