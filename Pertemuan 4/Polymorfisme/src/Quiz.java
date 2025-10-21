class Hewan {
    void suara(){
        System.out.println("Hewan Bersuara Umum");
    }
}

class sapi extends Hewan{
    @Override
    void suara(){
        System.out.println("Sapi: Moooooooo!");
    }
    void kegiatan(){
        System.out.println("Sapi sedang makan");
    }
}

class Burung extends sapi{
     @Override
    void suara(){
        System.out.println("Burung: cicitcuit!");
    }
    @Override
    void kegiatan(){
        System.out.println("Burung sedang Terbang");
    }
}

class Tokek extends Hewan{
    @Override
    void suara(){
        System.out.println("Tokek: tokek! tokek!");
    }
}


public class Quiz {
    public static void main(String[] args) {
        Hewan Tokek = new Tokek ();
        Hewan sapi = new sapi();
        sapi Burung = new Burung();

        sapi.suara();

        Tokek.suara();

        Burung.suara();

        Burung.kegiatan();
    }
}
