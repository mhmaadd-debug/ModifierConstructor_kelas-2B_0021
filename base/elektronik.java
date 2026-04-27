package base;
public class elektronik extends Produk {
    private int masaGaransi;
    private String merek;
    private static final double PPN = 0.11;

    public elektronik(String nama, String merek, double harga, int stock, int masaGaransi) {
        super(nama, harga, stock);
        this.masaGaransi = masaGaransi;
        this.merek = merek;
    }

    public void setGaransi(int masaGaransi) {
        this.masaGaransi = masaGaransi;
    }
    public int getGaransi() {
        return masaGaransi;
    }
    //override
    @Override
    public void displayInfo() {
       super.displayInfo();
       System.out.println("Masa Garansi: " + masaGaransi);
    }
   
    public double hitungPajak(int jumlahBeli) {
        return hitungTotalHarga(jumlahBeli) * PPN;
    }
    //versi 2
    public double hitungPajak(int jumlahBeli, double persenPajak) {
        return hitungTotalHarga(jumlahBeli) * (persenPajak/100);
    }

    public double hitungHargaSetelahPajak(int jumlahBeli) {
        return hitungTotalHarga(jumlahBeli) + hitungPajak(jumlahBeli);
    }
    
}
