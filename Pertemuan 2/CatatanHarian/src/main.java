import data.Catatan;
import data.logic.Validity;

public class main {
     public static void main(String[] args) throws Exception{
        System.out.println("--- Catatan Harian ---");

        Catatan catatanPenting = new Catatan(
            "Catatan Hari Kamis", 
            "Materi Mata kuliah PBO G (Constructor)", 
            "Dels_pbo", 
            "pancasila2024"
        );
        System.out.println("\nCatatan Awal =");
        System.out.println(catatanPenting.toString());

        // Menggunakan Getter untuk mengambil Judul
        System.out.println("\nJudul Catatan: " + catatanPenting.getJudul());

        // Menggunakan Setter untuk mengubah Isi
        catatanPenting.setIsi("Materi Mata Kuliah PBO (Visibility)");
        System.out.println("Isi Catatan Diubah: " + catatanPenting.getIsi());

        Validity validator = new Validity();
        String tryUserId = "Dels_pbo";
        String tryPassword = "pancasila2024";
        
        boolean result = validator.checkIdentity(catatanPenting, tryUserId, tryPassword);
        
        System.out.println("\n--- Hasil Cek Validasi Identitas ---");
        System.out.println("Input User ID: " + tryUserId);
        System.out.println("Input Password: " + tryPassword);
        System.out.println("Hasil Validasi: " + (result ? "BERHASIL/TRUE" : "GAGAL/FALSE"));

        // Contoh Gagal Validasi
        String wrongPassword = "Wrong Password";
        result = validator.checkIdentity(catatanPenting, tryUserId, wrongPassword);
        System.out.println("\n--- Contoh Gagal Validasi ---");
        System.out.println("Input Password: " + wrongPassword);
        System.out.println("Hasil Validasi: " + (result ? "BERHASIL/TRUE" : "GAGAL/FALSE"));
        
    }
    
}
