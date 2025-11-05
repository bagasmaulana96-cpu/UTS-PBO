package alatmusik;

class Alatmusik {
    String nama;
    
    void bermain() {
        System.out.println(nama + " dimainkan");
    }
}

class Gitar extends Alatmusik {
    int jumlahSenar = 6;
    
    @Override
    void bermain() {
        System.out.println(nama + " dipetik dengan " + jumlahSenar + " senar");
    }
}

public class AlatMusik {
    public static void main(String[] args) {
        Gitar gitar = new Gitar();
        gitar.nama = "Gitar";
        gitar.bermain();
    }
}