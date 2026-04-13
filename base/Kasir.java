package base;

public class Kasir {
   void cekProduk(Produk p) {
        System.out.println(p.stock); // Accessing public member
        System.out.println(p.harga); // Accessing protected member (allowed because Kasir is in the same package)
        System.out.println(p.kategori); // Accessing default member (allowed because Kasir is in the same package)
        // System.out.println(p.nama); // Error: nama is private // Not accessible outside the Produk class
        p.displayInfo(); // Accessing public method to display product information
    }
}