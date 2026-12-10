
package TugasprakP9;

public class Hewann {
    String nama;

    public Hewann(String nama) {
        this.nama = nama;
    }

    void makan() {
        System.out.println(nama + " sedang makan");
    }
}

class Kucing extends Hewann {

    public Kucing(String nama) {
        super(nama);
    }

    void display() {
        System.out.println("Nama hewan: " + nama);
    }
} 
