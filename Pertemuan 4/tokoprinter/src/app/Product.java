package app;

class Product {
    protected String nama;
    protected float harga;

    public Product(String nama, float harga){
        this.nama = nama;
        this.harga = harga;
    }

    public void displayInfo(){
        System.out.println("Nama Produk : " + this.nama);
        System.out.println("Harga Produk : " + this.harga);
    } 
}
