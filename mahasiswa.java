/**
 * Mewakili seorang mahasiswa di sistem akademik.
 * Kelas ini menyimpan informasi dasar seperti nama dan NIM.
 *
 * @author Nama Anda
 * @version 1.0
 * @since 2025-11-09
 */
public class Mahasiswa {

    /**
     * Nama lengkap mahasiswa.
     */
    private String nama;

    /**
     * Nomor Induk Mahasiswa (NIM) unik.
     */
    private String nim;

    /**
     * Membuat objek Mahasiswa baru.
     * Konstruktor ini menginisialisasi nama dan NIM.
     *
     * @param nama Nama lengkap mahasiswa.
     * @param nim  Nomor Induk Mahasiswa.
     */
    public Mahasiswa(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
    }

    /**
     * Mengambil (get) nama mahasiswa.
     *
     * @return String yang berisi nama mahasiswa.
     */
    public String getNama() {
        return this.nama;
    }

    /**
     * Mengambil (get) NIM mahasiswa.
     *
     * @return String yang berisi NIM mahasiswa.
     */
    public String getNim() {
        return this.nim;
    }

    /**
     * Metode utama untuk menjalankan contoh sederhana.
     *
     * @param args Argumen baris perintah (tidak digunakan).
     */
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa("Budi Santoso", "12345678");
        
        System.out.println("Contoh proyek JavaDocs.");
        System.out.println("Nama: " + mhs1.getNama());
        System.out.println("NIM: " + mhs1.getNim());
    }
}