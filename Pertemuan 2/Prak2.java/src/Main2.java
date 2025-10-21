import com.univ.Mahasiswa;

public class Main2 {
    public static void main(String[] args) throws Exception{
        Mahasiswa Diana = new Mahasiswa("4524210025", "Diana", "Fahreza");
        Mahasiswa David = new Mahasiswa("4524210098", "David", "Giono");
        

        System.out.println("Data Mahasiswa 1");
        Diana.belajar();

        System.out.println("Data Mahasiswa 1");
        David.ujian();
    }

}
