
package TugasprakP10;

public class Kendaraan {
    //soal no 7
    String model;
    void informasi(){
    }
}

class Mobil extends Kendaraan{
    String nama;
    String jenis;

    public Mobil(String model, String nama, String jenis){
        super.model = model;
        this.nama = nama;
        this.jenis = jenis;
    }
    @Override
   void informasi(){
       System.out.println("Model Kendaraan : " + super.model);
       System.out.println("Nama Kendaraan  : " + this.nama);
       System.out.println("Jenis Kendaraan : " + this.jenis);
   } 
}
class Pesawat extends Kendaraan{
    String nama;
    String jenis;

    public Pesawat(String model, String nama, String jenis){
        super.model = model;
        this.nama = nama;
        this.jenis = jenis;
    }
    @Override
   void informasi(){
       System.out.println("Model Kendaraan : " + super.model);
       System.out.println("Nama Kendaraan  : " + this.nama);
       System.out.println("Jenis Kendaraan : " + this.jenis);
   } 
}
class Kereta extends Kendaraan{
    String nama;
    String jenis;

    public Kereta(String model, String nama, String jenis){
        super.model = model;
        this.nama = nama;
        this.jenis = jenis;
    }
    @Override
   void informasi(){
       System.out.println("Model Kendaraan : " + super.model);
       System.out.println("Nama Kendaraan  : " + this.nama);
       System.out.println("Jenis Kendaraan : " + this.jenis);
   } 
}
