package app;


public class Printer extends Product {
    protected String merk;
    protected String tipe;

    public Printer(String nama, float harga, String merk, String tipe){
        super(nama, harga);
        this.merk = merk;
        this.tipe = tipe;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        
    }

    public void displayInfoDetail(){
        System.out.println("Merek Produk : " + this.merk);
        System.out.println("Tipe Produk : " + this.tipe);
    }
}
