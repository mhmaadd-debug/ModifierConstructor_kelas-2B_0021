package base;

public class Produk {
    private String nama;
    private double harga;
    private int stock;
    
//constructor
    public Produk(String nama, double harga, int stock) {
        this.nama = nama;
        this.harga = harga;
        this.stock = stock;
}
    public double getHarga(){
        return harga;
    }
    public int getStock(){
        return stock;
    }
    public String getNama(){
        return nama;
    }
    public void setHarga(double harga){
        this.harga = harga;
    }
    public void setStock(int stock){
        this.stock = stock;
    }

//     public void displayInfo() {
//         System.out.println("Produk: " + nama);
//         System.out.println("Harga: " + harga);
//         System.out.println("Stok: " + stock);
//         System.out.println("-----------------------");
// } 
 }
