 //package: berbeda, bukan subclass - class main

    // import base.Produk; //import class Produk dari package elektronik
    import base.elektronik; //import class elektronik dari package elektronik
    import base.makanan; //import class makanan dari package elektronik

public class Main {
    public static void main(String[] args) {
        elektronik e = new elektronik("mesin cuci", 10000, 5, 1);
        e.setGaransi(12);
        e.displayInfo();

        makanan m = new makanan("indomie", 5000, 5, 12);
        m.setExpired(24);
        m.displayInfo();
    }
}
