 //package: berbeda, bukan subclass - class main

    // import base.Produk; //import class Produk dari package elektronik
    import base.elektronik; //import class elektronik dari package elektronik
    import base.makanan; //import class makanan dari package elektronik

public class Main {
    public static void main(String[] args) {
   
        elektronik laptop = new elektronik ("Laptop Asus", "Asus", 8500000, 10, 2);
        elektronik hp = new elektronik("HP iphone","iphone", 5000000, 15, 2 );
        makanan indomie = new makanan("indomie goreng", 3500, 100, "2030-12-1", "indomie" );
        makanan roti = new makanan("Sari Roti", 4000, 500, "2030-12-01", "Roti");

        //overriding -satu nama untuk semua
        System.out.println("=====DAFTAR PRODUK======");
        laptop.displayInfo(); //versi Elektronik
        hp.displayInfo(); //versi Elektronik
        indomie.displayInfo(); //versi Makanan
        roti.displayInfo(); //versi Makanan

        //overloading hitungPajak()
        System.out.println("=======Rincikan pajak Elektronik=======");

        //versi 1 -pajak standart
        double pajakLaptop = laptop.hitungPajak(1);
        double totalLaptop = laptop.hitungHargaSetelahPajak(1);
        System.out.println("Laptop x1 (PPN standart 11%");
        System.out.println("subtotal : Rp" + laptop.hitungTotalHarga(1));
        System.out.println("Pajak : Rp" + pajakLaptop);
        System.out.println("Total : Rp" + totalLaptop);

        //versi 2 - pajak custom 5% 
        double pajakHPCustom = hp.hitungPajak(1, 5);
        System.out.println("\nHP Iphone x2 (pajak custom 5%)");
        System.out.println("subtotal : Rp" + hp.hitungTotalHarga(2));
        System.out.println("Pajak : Rp" + pajakHPCustom);
        System.out.println("Total : Rp" + (hp.hitungTotalHarga(2) + pajakHPCustom));

        //overloading
        System.out.println("\n ====Rincian diskon Makanan");

        //versi 1
        System.out.println("indomie x10 (diskon otomatis)");
        System.out.println("subtotal : Rp" + indomie.hitungTotalHarga(10));
        System.out.println("Diskon : Rp" +indomie.hitungDiskon(10));
        System.out.println("Total : Rp" + indomie.hitungHargaSetelahDiskon(10));

        //versi 2
        System.out.println("\nRoti x5 (diskon custom 15%");
        System.out.println("subtotal : Rp" + roti.hitungTotalHarga(5));
        System.out.println("Diskon : Rp" + roti.hitungDiskon(5, 15));
        System.out.println("total : Rp" + (roti.hitungTotalHarga(5)- roti.hitungDiskon(5, 15)));

        // Transaksi 
        System.out.println("\n====TRANSAKSI=====");
        laptop.beli(1);
        hp.beli(2);
        indomie.beli(10);
        roti.beli(5);

        
       } 

}
