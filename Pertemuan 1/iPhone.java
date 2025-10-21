public class iPhone {
    String color;
    String storage;

    public void nyala() {System.out.println("iPhone warna " + this.color + " dengan " + this.storage + " Menyala");}
    public void mati() {System.out.println("iPhone warna " + this.color + " dengan " + this.storage + " Mati");}
    public void berdering() {System.out.println("iPhone warna " + this.color + " dengan " + this.storage + " Berdering");}
    public void videocall() {System.out.println("iPhone warna " + this.color + " dengan " + this.storage + " Video Call");}
    public void spesifikasi() {System.out.println("iPhone warna " + this.color + " dengan spesifikasi " + this.storage );}

    public static void main(String[] args){
        iPhone iGold = new iPhone();
        iPhone iGreen = new iPhone();
        iPhone iGrey = new iPhone();
        iPhone iDarkGrey = new iPhone();
        iPhone iBlue = new iPhone();

        iGold.color = "Gold";
        iGreen.color = "Green";
        iGrey.color = "Grey";
        iDarkGrey.color = "Dark Grey";
        iBlue.color = "Blue";

        iGold.storage = "64GB";
        iGreen.storage = "128GB";
        iGrey.storage = "512GB";
        iDarkGrey.storage = "64GB";
        iBlue.storage = "1000GB";

        iGold.nyala();
        iGreen.mati();
        iGrey.berdering();
        iDarkGrey.videocall();
        iBlue.spesifikasi();
    }
}