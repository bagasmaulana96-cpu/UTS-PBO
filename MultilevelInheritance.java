package multilevel.inheritance;

class Pegawai {
    String nama;
    
    void bekerja() {
        System.out.println(nama + " sedang bekerja");
    }
}

class Manajer extends Pegawai {
    void memimpinRapat() {
        System.out.println(nama + " memimpin rapat");
    }
}

class Direktur extends Manajer {
    void buatKebijakan() {
        System.out.println(nama + " membuat kebijakan");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        Direktur direktur = new Direktur();
        direktur.nama = "Bambang";
        
        // Method dari Pegawai
        direktur.bekerja();
        
        // Method dari Manajer
        direktur.memimpinRapat();
        
        // Method dari Direktur
        direktur.buatKebijakan();
    }
}