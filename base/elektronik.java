package base;
public class elektronik extends Produk {
    private int masaGaransi;

    public elektronik(String nama, double harga, int stock, int masaGaransi) {
        super(nama, harga, stock);
        this.masaGaransi = masaGaransi;
    }

    public void setGaransi(int masaGaransi) {
        this.masaGaransi = masaGaransi;
    }

    public int getGaransi() {
        return masaGaransi;
    }

    public void displayInfo() {
       super.displayInfo();
       System.out.println("Masa Garansi: " + masaGaransi);
    }
    
}
