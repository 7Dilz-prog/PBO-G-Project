package app;

public class main {
    public static void main(String[] args) throws Exception{
        InkjetPrinter Canon = new InkjetPrinter("Canon G2770", 20000000, "Canon", "INKJET Printer", 
        4);
        LaserPrinter Epson = new LaserPrinter("Epson L3210 ", 25000000, "Epson", "Laser Printer", 
        7, 100);

        System.out.println("====================================");
        System.out.println("       Printer INKJET Printer       ");
        System.out.println("====================================");

        Canon.displayInfo();

        System.out.println();

        Canon.displayInfoDetail();

        System.out.println();

        Canon.showInkDetails();
        
        System.out.println();

        System.out.println("====================================");
        System.out.println("       Printer LASER Printer      ");
        System.out.println("====================================");

        Epson.displayInfo();

        System.out.println();

        Epson.displayInfoDetail(); 

        System.out.println();

        Epson.showLaserDetails();
    }
}
