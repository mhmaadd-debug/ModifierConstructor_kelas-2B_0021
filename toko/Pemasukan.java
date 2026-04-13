package toko;

import base.Produk; //import class Produk dari package base elektronik

public class Pemasukan extends Produk  {
    //atribut untuk menyimpan total pemasukan
    private double totalPemasukan;
    
    public Pemasukan(String nama, String kategori, double harga, int stock) {
        super(nama, kategori, harga, stock); // Memanggil konstruktor dari kelas Produk
        this.totalPemasukan = 0; // Inisialisasi total pemasukan
    }
    void tambahPemasukan(int jumlah) {
if (jumlah <= stock) {
        totalPemasukan += jumlah * harga; // protected - boleh diakses karena Pemasukan berada dalam package yang sama dengan Produk
        stock -= jumlah; // Mengurangi stok produk // public - boleh diakses karena stock adalah anggota public  
} else {
    System.out.println("Stok tidak cukup");
}
}
}
