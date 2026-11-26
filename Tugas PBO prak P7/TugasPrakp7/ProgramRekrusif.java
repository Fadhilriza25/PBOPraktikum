
package TugasPrakp7;

public class ProgramRekrusif {
    int angka;
    public int Faktorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            return n * Faktorial(n - 1);
        }
    }
    int hasil;
    
    public void Tampil(){
        System.out.println("Faktorial dari " + angka + " adalah : " + hasil);
    }
     
}

