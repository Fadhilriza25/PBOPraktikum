
package TugasPrakp7;

public class TebakTahun {
    int bulan, tanggal;
    
    int tebakTahun (int bulan, int tanggal){
        int hasil;
        hasil = (bulan * 100) + tanggal;
        return hasil;
    }
}
