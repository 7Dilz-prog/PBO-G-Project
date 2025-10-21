package app;

public class InkjetPrinter extends Printer{
    protected int jumlahWarna;

    public InkjetPrinter(String nama, float harga, String merk, String tipe, int jumlahWarna){
        super(nama, harga, merk, tipe);
        this.jumlahWarna = jumlahWarna;
    }

    @Override
    public void displayInfoDetail(){
        super.displayInfoDetail();
    }

    public void showInkDetails(){
        System.out.println("Jumlah Warna : " + this.jumlahWarna + "jenis warna");
    }
}
