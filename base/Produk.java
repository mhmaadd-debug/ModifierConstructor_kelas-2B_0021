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
    public double hitungTotalHarga(int jumlah) {
        return harga * jumlah;
    } 
    public void beli(int jumlahBeli) {
        if (jumlahBeli <= 0) {
            System.out.println("jumlah beli harus lebih dari 0!");
            return;
        }
        if (jumlahBeli > stock) {
            System.out.println("stock " + nama + "tidak cukup! tersisa: " + stock);
            return;
        } 
        stock -= jumlahBeli;
        
    }
    public void displayInfo() {
        System.out.println("Produk: " + nama);
        System.out.println("Harga: " + harga);
        System.out.println("Stok: " + stock);
        System.out.println("-----------------------");
}
 }
