package base;

public class Produk {
    private String nama;
     String kategori;
    protected double harga;
    public int stock;
    
//constructor
    public Produk(String nama, String kategori, double harga, int stock) {
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
        this.stock = stock;
}

    public void displayInfo() {
        System.out.println("Produk: " + nama);
        System.out.println("Kategori: " + kategori);
        System.out.println("Harga: " + harga);
        System.out.println("Stok: " + stock);
        System.out.println("-----------------------");
} 
}
