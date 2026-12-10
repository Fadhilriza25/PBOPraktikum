
package TugasprakP9;

public class Kubus {
    private double sisi;

    public Kubus(double sisi) {
        this.sisi = sisi;
    }
    
    double getSisi(){
        return this.sisi;
    }
    
    public double HitungVolume(){
        return sisi * sisi * sisi;
    }
}

class HitungKubus extends Kubus{

    public HitungKubus(double sisi) {
        super(sisi);
    }
    
     public double HitungVolume(){
        return getSisi() * getSisi() * getSisi();
    }
    
}
 