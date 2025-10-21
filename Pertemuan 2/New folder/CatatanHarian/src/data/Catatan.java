package data;

public class Catatan {
    private String judul;
    private String isi;
    private String ID;
    private String password;

    public  Catatan(){
        this.judul = "Catatan Hari Kamis";
        this.isi = "Isinya masih Kosong";
        this.ID = "user_default";
        this.password = "pass_default";
    }

    public Catatan (String judul, String isi, String ID, String password){
        this.judul = judul;
        this.isi = isi;
        this.ID = ID;
        this.password = password;
    }

    public void setJudul(String judul){
        this.judul = judul;
    }

    public void setIsi(String isi){
        this.isi = isi;
    }

    public void setID(String ID){
        this.ID = ID;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public String getJudul() {
        return judul;
    }

    public String getIsi() {
        return isi;
    }

    public String getUserId() {
        return ID;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "Judul: " + judul + "\nIsi: " + isi + "\nUser ID: " + ID;
    }
}
