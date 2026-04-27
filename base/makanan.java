package base;
public class makanan extends Produk {
    private String expiredDate;
    private String kategori;

    public makanan(String nama, double harga, int stock, String expiredDate, String kategori) {
        super(nama, harga, stock);
        this.expiredDate = expiredDate;
        this.kategori = kategori; 
    }

    public void setExpired(String expiredDate) {
        this.expiredDate = expiredDate;
    }

    public String getExpired() {
        return expiredDate;
    }
    public String getKategori() {
        return kategori;
    }
    @Override
    public void displayInfo() {
        System.out.println("[MAKANAN]");
       super.displayInfo();
       System.out.println("Expired Date: " + expiredDate);
       System.out.println("Kategori : " + kategori);
       System.out.println("===============================");
    }

    //overloding
    //versi 1 - diskon otomatis jika beli >= 10
    public double hitungDiskon(int jumlahBeli) {
        if (jumlahBeli >= 10) return hitungTotalHarga(jumlahBeli) * 0.05;
        return 0;
    }

    //versi 2 - diskon dengan persentase custom
   public double hitungDiskon(int jumlahBeli, double persenDiskon) {
    return hitungTotalHarga(jumlahBeli) * (persenDiskon / 100);
   }

   public double hitungHargaSetelahDiskon(int jumlahBeli) {
    return hitungTotalHarga(jumlahBeli) - hitungDiskon(jumlahBeli);
   }
}


//presensi: 84ade7