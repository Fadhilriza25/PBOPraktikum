
package TugasPrakp7;

public class PersegiPanjang {
    float p, l;
    float hasil;

    public PersegiPanjang(float p, float l) {
        this.p = p;
        this.l = l;
    }
    float Keliling (){
        hasil = 2 * (this.p + this.l);
        return hasil;
    }
}
