package app;

public class LaserPrinter extends Printer {
    protected int KecepatanCetak;

    public LaserPrinter(String nama, float harga, String merk, String tipe, int jumlahWarna, int KecepatanCetak){
        super(nama, harga, merk, tipe);
        this.KecepatanCetak = KecepatanCetak;
    }

    @Override
    public void displayInfoDetail(){
        super.displayInfoDetail();
    }
    
    public void showLaserDetails(){
        System.out.println("Kecepatan Cetak : " + this.KecepatanCetak + " detik");
    }
}
