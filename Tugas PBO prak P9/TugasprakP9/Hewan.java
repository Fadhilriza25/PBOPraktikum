
package TugasprakP9;

class Hewan {
    String contoh;

    public Hewan(String contoh) {
        this.contoh = contoh;
    }

    void tampilkan() {
        System.out.println("" + this.contoh);
    }
}

class HewanDuaKaki extends Hewan {
    public HewanDuaKaki(String contoh) {
        super(contoh);
    }
    void tampilkan() {
        System.out.println("-hewan berkaki dua: " + super.contoh);
        
    }
}

class HewanEmpatKaki extends Hewan {
    public HewanEmpatKaki(String contoh) {
        super(contoh);
    }
    void tampilkan() {
        System.out.println("-hewan berkaki empat: " + super.contoh);
        
    }
}

class HewanEnamKaki extends Hewan {
    public HewanEnamKaki(String contoh) {
        super(contoh);
    }
    void tampilkan() {
        System.out.println("-hewan berkaki enam: " + super.contoh);
        
    }
}

class HewanDelapanKaki extends Hewan {
    public HewanDelapanKaki(String contoh) {
        super(contoh);
    }
    void tampilkan() {
        System.out.println("-hewan berkaki delapan: " + super.contoh);
        
    }
}

