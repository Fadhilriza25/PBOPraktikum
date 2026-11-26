
package TugasPrakp7;

public class MekanismeClass {
    // Mekanisme pembuatan class menjadi object
    //1. buat class terlebih dahulu, didalam class kita harus menentukan atribut (nilai2 dalam class) dan methode (prilaku class)
    //2. membuat constructor, class harus membuat constructor karena fungsinya memberikan nilai awal pada object, penulisan constructor harus sama dengan nama class
    //3. membuat class main (utama) untuk melakukan instansiasi / pembuatan objek pada class
    //4. mengakses atau menjalankan sebuah methode pada class dengan pemanggilan objek
    
    //atribute
    String nama, npm, jurusan;

    //constructor
    public MekanismeClass(String nama, String npm, String jurusan) {
        this.nama = nama;
        this.npm = npm;
        this.jurusan = jurusan;
    }
    
    void Belajar(){
        System.out.println("Mahasiswa " + this.nama + " dengan npm " + this.npm + " sedang belajar matkul " + this.jurusan);
    }
    
    
}
