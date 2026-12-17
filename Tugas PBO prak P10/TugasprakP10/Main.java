
package TugasprakP10;

public class Main {
    public static void main(String[] args) {
        //soal no 7
        Mobil m = new Mobil("Mobil", "Pajero Sport", "SUV");
        m.informasi();
        System.out.println("");
        Pesawat p = new Pesawat("Pesawat", "Lion air", "Jet");
        p.informasi();
        System.out.println("");
        Kereta k = new Kereta("Kereta", "KAI", "Kereta Cepat");
        k.informasi();
        
    }
}
