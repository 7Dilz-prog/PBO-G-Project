public class Main {
    public static void main(String[] args) {
        // Membuat objek lampu
        Lampu lampuKamar = new Lampu("Lampu Kamar");
        Lampu lampuTeras = new Lampu("Lampu Teras");
        Lampu lampuDapur = new Lampu("Lampu Dapur");

        // Cek status awal
        lampuKamar.statusLampu();
        lampuTeras.statusLampu();
        lampuDapur.statusLampu();

        // Nyalakan lampu kamar
        lampuKamar.on();
        lampuKamar.statusLampu();

        // Matikan lampu kamar
        lampuKamar.off();
        lampuKamar.statusLampu();

        // Nyalakan lampu teras
        lampuTeras.on();
        lampuTeras.statusLampu();

        lampuDapur.off();
        lampuDapur.statusLampu();
    }
}
