 //package: berbeda, bukan subclass - class main

    import base.Produk; //import class Produk dari package elektronik

public class Main {
    public static void main(String[] args) {
       Produk p = new Produk("Laptop","Elektronik", 15000, 10);

       //String nama, String kategori, double harga, int stock
     System.out.println(p. stock); //public - boleh diakses karena stock adalah anggota public
    //System.out.println(p.harga); //protected - tidak boleh diakses karena Main berada dalam package yang berbeda dengan Produk, proctected hanya bisa diakses oleh subclass atau class dalam package yang sama
    //system.out.println(p.kategori); //default - tidak boleh diakses karena Main berada dalam package yang berbeda dengan Produk, default hanya bisa diakses oleh class dalam package yang sama
    //System.out.println(p.nama); //private - tidak boleh diakses karena nama adalah anggota private

    p.displayInfo(); //public - boleh diakses karena tampilInfo adalah anggota public
    }
   
}
