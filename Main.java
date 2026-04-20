 //package: berbeda, bukan subclass - class main

    import base.Produk; //import class Produk dari package elektronik

public class Main {
    public static void main(String[] args) {
       Produk p = new Produk("Laptop", 5000, 100);

       System.out.println(p.getNama());
       System.out.println(p.getHarga());
       p.setHarga(20000);
       p.setStock(150);
       System.out.println(p.getNama());
       System.out.println(p.getHarga());
       System.out.println(p.getNama());
       System.out.println(p.getStock());
    }
   
}
