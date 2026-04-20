package base;
public class makanan extends Produk {
    private int expiredDate;

    public makanan(String nama, double harga, int stock, int expiredDate) {
        super(nama, harga, stock);
        this.expiredDate = expiredDate;
    }

    public void setExpired(int expiredDate) {
        this.expiredDate = expiredDate;
    }

    public int getExpired() {
        return expiredDate;
    }

    public void displayInfo() {
       super.displayInfo();
       System.out.println("Expired Date: " + expiredDate);
    }
    
}
