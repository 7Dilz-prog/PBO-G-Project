package app;

public class main {
    public static void main(String[] args) throws Exception{
        // InkjetPrinter: 8 argumen (..., jumlahCetak, jumlahWarna)
        InkjetPrinter Canon = new InkjetPrinter("PIXMA E470", 820000, "Canon", 
        "INKJET Printer", "Laporan PBO", "A4", 4, 4); 

        // LaserPrinter: 8 argumen (..., jumlahCetak, KecepatanCetak)
        LaserPrinter Epson = new LaserPrinter("Aculaser C500DN", 13900000, "Epson", 
        "Laser Printer", "Laporan Basis Data", "A4", 10, 100);

        System.out.println("====================================");
        System.out.println("       Printer INKJET Printer       ");
        System.out.println("====================================");

        Canon.displayInfo();

        System.out.println();

        Canon.displayInfoDetail();

        System.out.println();

        Canon.showInkDetails();
        
        System.out.println();

        Canon.printDocuments(); 

        System.out.println();

        Canon.setDocument(2);
        Canon.printDocuments();

        System.out.println();

        Canon.setDocument("Laporan Praktikum PBO G");
        Canon.printDocuments(); 

        System.out.println();

        System.out.println("====================================");
        System.out.println("       Printer LASER Printer      ");
        System.out.println("====================================");

        Epson.displayInfo();

        System.out.println();

        Epson.displayInfoDetail(); 

        System.out.println();

        Epson.showLaserDetails();

        System.out.println();

        Epson.printDocuments();

        System.out.println();

        Epson.setDocument(5);
        Epson.printDocuments();

        System.out.println();

        Epson.setDocument("Laporan Praktikum Basis Data B");
        Epson.printDocuments(); 

        System.out.println();
    }
}