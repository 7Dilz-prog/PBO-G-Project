package app;

public class Main {
    public static void main(String[] args) throws Exception {
        Karyawan Ridho = new Karyawan("12345", "Ridho");
        Ridho.getInfo();
        Ridho.absenPagi();
        Ridho.kerja();
        Ridho.absenPulang();

        System.out.println();

        Karyawan Mizu = new Karyawan("98765", "Mizu");
        Mizu.getInfo();
        Mizu.absenPagi();
        Mizu.kerja();
        Mizu.absenPulang();

        System.out.println();

        Dosen Dyah = new Dosen("78967", "Dyah", "3332187");
        Dyah.getInfo();
        Dyah.absenPagi();
        Dyah.kerja();
        Dyah.absenPulang();

        System.out.println();

        Dosen Bahlil = new Dosen("125436", "Bahlil", "3201087");
        Bahlil.getInfo();
        Bahlil.absenPagi();
        Bahlil.kerja();
        Bahlil.absenPulang();
    }
}