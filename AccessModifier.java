package access.modifier;
class AkunBank {
    private String nomorRekening;
    protected double saldo;
    public String namaPemilik;
    
    public String getNomorRekening() {
        return nomorRekening;
    }
    
    public void setNomorRekening(String noRek) {
        this.nomorRekening = noRek;
    }
}

class RekeningTabungan extends AkunBank {
    void tampilkanInfo() {
        // System.out.println("No Rek: " + nomorRekening); // nomerRekening bertipe private di class AkunBank jadi tidak bisa langsung di akses dari subclass RekenigTabungan
        System.out.println("No Rek: " + getNomorRekening()); // menggunakan getter method agar bisa di akses dari subclass
        System.out.println("Saldo: " + saldo); // saldo bertipe protected jadi bisa diakses langsung di subclass 
        System.out.println("Nama: " + namaPemilik); // namaPemilik bertipe public jadi bisa diakses dari mana saja
    }
    
    void setor(double jumlah) {
        saldo += jumlah;
        System.out.println("Setor Rp " + jumlah + " berhasil");
    }
}

public class AccessModifier {
    public static void main(String[] args) {
        RekeningTabungan rek = new RekeningTabungan();
        rek.setNomorRekening("123456");
        rek.namaPemilik = "Yanto"; // namaPemilik bertipe public jadi bisa diakses dan diubah langsung dari luar class
        // rek.saldo = 100000; // saldo bertipe protected jadi tidak bisa diakses dari luar class atau subclass
        
        rek.setor(500000);
        rek.tampilkanInfo();
    }
}

