/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasprakP9;

public class LuasSegitiga {
    protected double alas;
    protected double tinggi;

    public LuasSegitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    public double luas() {
        return 0.5 * alas * tinggi;
    }
}

class HitungSegitiga extends LuasSegitiga {

    public HitungSegitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }

    public double luas() {
        return 0.5 * alas * tinggi;
    }
}



