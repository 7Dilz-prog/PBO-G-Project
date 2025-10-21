package app;

public class LaserPrinter extends Printer {
    protected int KecepatanCetak;

    public LaserPrinter(String nama, float harga, String merk, String tipe, String namaDokumen, 
    String jenis, int jumlah, int KecepatanCetak){
        super(nama, harga, merk, tipe, namaDokumen, jenis, jumlah); 
        this.KecepatanCetak = KecepatanCetak;
    }

    @Override
    public void displayInfoDetail(){
        super.displayInfoDetail();
    }
    
    public void showLaserDetails(){
        System.out.println("Kecepatan Cetak : " + this.KecepatanCetak + " detik");
    }

     @Override
    public void printDocuments(){
        super.printDocuments();
    }
}