
package TugasPrakp8;

public class Pangkat {
    double angka;
    double pangkat;
    

    public Pangkat(int angka, int pangkat) {
        this.angka = angka;
        this.pangkat = pangkat;
    }
    double perhitunganPangkat(){
        double hasil = 1;
       for(int i = 0; i< this.pangkat; i++){
           hasil*=this.angka;
       } 
       if (this.pangkat < 0){
           hasil = 1/hasil;
       }
       return hasil;
    }
}
