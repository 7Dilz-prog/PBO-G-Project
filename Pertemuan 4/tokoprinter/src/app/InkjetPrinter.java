package app;

public class InkjetPrinter extends Printer{
    protected int jumlahWarna;

    // KONSTRUKTOR DIPERBAIKI (total 8 argumen, 7 di-super(), 1 di-this)
    public InkjetPrinter(String nama, float harga, String merk, String tipe, 
    String namaDokumen, String jenis, int jumlah, int jumlahWarna){
        super(nama, harga, merk, tipe, namaDokumen, jenis, jumlah); 
        this.jumlahWarna = jumlahWarna;
    }

    @Override
    public void displayInfoDetail(){
        super.displayInfoDetail();
    }

    public void showInkDetails(){
        System.out.println("Jumlah Warna : " + this.jumlahWarna + " jenis warna"); 
    }

    @Override
    public void printDocuments(){
        super.printDocuments();
    }
}