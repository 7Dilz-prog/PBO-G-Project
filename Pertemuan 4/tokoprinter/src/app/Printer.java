package app;

public class Printer extends Product {
    protected String merk;
    protected String tipe;
    protected String jenis;
    protected String namaDokumen;
    protected int jumlah; 

    public Printer(String nama, float harga, String merk, String tipe, 
    String namaDokumen, String jenis, int jumlah) { 
        super(nama, harga);
        this.merk = merk;
        this.tipe = tipe;
        this.namaDokumen = namaDokumen;
        this.jenis = jenis;
        this.jumlah = jumlah; 
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
    }

    public void displayInfoDetail(){
        System.out.println("Merek Produk : " + this.merk);
        System.out.println("Tipe Produk : " + this.tipe);
    }

    // Overriding
    public void printDocuments(){
        System.out.println("Mencetak " + this.namaDokumen + 
        " dengan kertas " +  this.jenis  + " sebanyak " + this.jumlah + " Lembar.");
    }

    // OVERLOADING 1
    public void setDocument(int jumlahCetak){
        this.jumlah = jumlahCetak; // PERBAIKAN: Menyimpan nilai baru
        System.out.println("Set Dokumen: Dokumen hanya jadi dicetak "
        + this.jumlah + " lembar saja");
    }

    // OVERLOADING 2
    public void setDocument(String newNamaDokumen){
        this.namaDokumen = newNamaDokumen;
        System.out.println("Set dokumen: Nama dokumen harus diubah menjadi: " 
        + this.namaDokumen);
    }
}
