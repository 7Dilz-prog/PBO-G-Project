package app;

public class pelanggan {
    protected String idPelanggan;
    protected String nama;
    protected double  saldo;

    public pelanggan(String idPelanggan, String nama, double saldo){
        this.idPelanggan = idPelanggan;
        this.nama = nama;
        this.saldo = saldo;
    }

    public void beliMakanan(double harga){
        System.out.println(this.nama + ": absen pagi");
    }

    public void kerja(){
        System.out.println(this.nama + ": sedang bekerja");
    }

    public void absenPulang(){
        System.out.println(this.nama + ": absen pulang");
    }

    public void getInfo(){
        System.out.println("Kode Karyawan: " + this.KodeKaryawan);
        System.out.println("Nama : " + this.nama);
    }
}
