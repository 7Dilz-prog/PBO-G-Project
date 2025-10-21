public class main {
    public static void main(String[] args) {
        Handphone[] daftarHandphones = new Handphone[2];

        daftarHandphones[0] = new Smartphone("Samsung", "Galaxy A33 5G");
        daftarHandphones[1] = new FeaturePhone("Apple", "Iphone 14 Pro Max");

        for (Handphone hp : daftarHandphones){
            hp.nyalakan();
            hp.telepon("085215770771");
            hp.matikan();
            System.out.println();
        }

        for (Handphone hp : daftarHandphones){
            if (hp instanceof Smartphone){
                ((Smartphone)hp).aksesInternet();
            }
            else if (hp instanceof FeaturePhone){
                ((FeaturePhone)hp).mainGameSnake();
            }
        }
    }
}
