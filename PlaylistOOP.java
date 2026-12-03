/*
 * Tugas Kelompok ke-1 - COSC6025 Data Structures and Algorithm Analysis
 * Topik: Introduction to OOP & Data Structures (Sistem Manajemen Playlist Musik)
 *
 * Identitas Kelompok:
 * 1. ALBAR ANDARU PUTRA      (2902864695)
 * 2. ELWEIK DINATA HALOHO    (2902857834)
 * 3. IRFAN FATTAH KUSUMA AJI (2902864562)
 * 4. JHENNY INDAH SYAFITRI   (2902839592)
 */

/**
 * Class Lagu merepresentasikan satu entitas lagu dalam playlist.
 * Menerapkan enkapsulasi dengan atribut private serta getter dan setter.
 */
class Lagu {
    private String judul;
    private String artis;
    private double durasi; // dalam satuan menit

    // Constructor untuk menginisialisasi data lagu saat objek dibuat
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        setDurasi(durasi);
    }

    // Getter dan Setter untuk menjaga enkapsulasi atribut private
    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        if (judul != null && !judul.trim().isEmpty()) {
            this.judul = judul.trim();
        }
    }

    public String getArtis() {
        return artis;
    }

    public void setArtis(String artis) {
        if (artis != null && !artis.trim().isEmpty()) {
            this.artis = artis.trim();
        }
    }

    public double getDurasi() {
        return durasi;
    }

    public void setDurasi(double durasi) {
        if (durasi > 0) {
            this.durasi = durasi;
        }
    }

    // Menampilkan informasi lengkap satu lagu (judul, artis, dan durasi)
    public void tampilkanInfo() {
        System.out.printf("Judul: %s | Artis: %s | Durasi: %.2f menit%n", judul, artis, durasi);
    }
}

/**
 * Class User berperan sebagai parent class bagi Admin dan Member.
 * Menyimpan identitas pengguna dan mendefinisikan method tampilkanAkses()
 * yang akan di-override oleh setiap child class (polymorphism).
 */
class User {
    private String nama;

    // Constructor untuk menginisialisasi nama pengguna
    public User(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama != null && !nama.trim().isEmpty()) {
            this.nama = nama.trim();
        }
    }

    // Method dasar hak akses yang akan dioverride oleh class turunan
    public void tampilkanAkses() {
        System.out.println("User " + nama + " memiliki akses standar sistem playlist.");
    }
}

/**
 * Class Admin mewarisi class User (inheritance).
 * Bertugas menambahkan lagu ke array playlist dan melihat daftar lagu tersimpan.
 */
class Admin extends User {

    // Constructor memanggil constructor parent class User
    public Admin(String nama) {
        super(nama);
    }

    // Override tampilkanAkses() untuk menampilkan hak akses khusus Admin (polymorphism)
    @Override
    public void tampilkanAkses() {
        System.out.println("[Akses Admin] " + getNama() + ": dapat menambahkan lagu baru dan melihat daftar lagu.");
    }

    // Menambahkan objek Lagu ke posisi indeks berikutnya pada array jika kapasitas masih tersedia
    public int tambahLagu(Lagu[] playlist, int jumlahLagu, Lagu laguBaru) {
        if (jumlahLagu >= playlist.length) {
            System.out.println("Gagal menambahkan '" + laguBaru.getJudul() + "': kapasitas playlist sudah penuh.");
            return jumlahLagu;
        }
        playlist[jumlahLagu] = laguBaru;
        System.out.println("Berhasil menambahkan lagu: " + laguBaru.getJudul() + " - " + laguBaru.getArtis());
        return jumlahLagu + 1;
    }

    // Menampilkan seluruh lagu yang tersimpan di dalam array playlist
    public void lihatDaftarLagu(Lagu[] playlist, int jumlahLagu) {
        System.out.println("\n--- Daftar Lagu Tersimpan (Tampilan Admin) ---");
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }
        for (int i = 0; i < jumlahLagu; i++) {
            System.out.print((i + 1) + ". ");
            playlist[i].tampilkanInfo();
        }
    }
}

/**
 * Class Member mewarisi class User (inheritance).
 * Dapat menelusuri daftar lagu, mencari detail lagu berdasarkan judul,
 * serta menghitung rata-rata durasi seluruh lagu dalam playlist.
 */
class Member extends User {

    // Constructor memanggil constructor parent class User
    public Member(String nama) {
        super(nama);
    }

    // Override tampilkanAkses() untuk menampilkan hak akses khusus Member (polymorphism)
    @Override
    public void tampilkanAkses() {
        System.out.println("[Akses Member] " + getNama() + ": dapat menelusuri lagu, mencari detail lagu, dan menghitung rata-rata durasi.");
    }

    // Menelusuri dan menampilkan seluruh daftar lagu dalam array playlist
    public void lihatDaftarLagu(Lagu[] playlist, int jumlahLagu) {
        System.out.println("\n--- Daftar Lagu Playlist (Tampilan Member) ---");
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }
        for (int i = 0; i < jumlahLagu; i++) {
            System.out.print((i + 1) + ". ");
            playlist[i].tampilkanInfo();
        }
    }

    // Mencari lagu secara sekuensial pada array berdasarkan kata kunci judul (case-insensitive)
    public void cariLagu(Lagu[] playlist, int jumlahLagu, String kataKunci) {
        System.out.println("\nMencari lagu dengan judul \"" + kataKunci + "\":");
        boolean ditemukan = false;
        for (int i = 0; i < jumlahLagu; i++) {
            if (playlist[i].getJudul().toLowerCase().contains(kataKunci.toLowerCase())) {
                System.out.print("Ditemukan -> ");
                playlist[i].tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("Lagu dengan judul \"" + kataKunci + "\" tidak ditemukan.");
        }
    }

    // Menjumlahkan seluruh durasi lagu lalu membaginya dengan jumlah lagu tersimpan
    public double hitungRataRataDurasi(Lagu[] playlist, int jumlahLagu) {
        if (jumlahLagu == 0) {
            return 0.0;
        }
        double totalDurasi = 0.0;
        for (int i = 0; i < jumlahLagu; i++) {
            totalDurasi += playlist[i].getDurasi();
        }
        return totalDurasi / jumlahLagu;
    }
}

/**
 * Class utama PlaylistOOP untuk menjalankan seluruh fitur sistem manajemen playlist.
 */
public class PlaylistOOP {

    // Fungsi utama: menginisialisasi array playlist, menguji polymorphism, serta menjalankan aksi Admin dan Member
    public static void main(String[] args) {
        // Array berukuran tetap untuk menyimpan maksimal 10 objek Lagu
        Lagu[] playlist = new Lagu[10];
        int jumlahLagu = 0;

        Admin admin = new Admin("Irfan Fattah");
        Member member = new Member("Jhenny Indah");

        System.out.println("====================================================");
        System.out.println("      SISTEM MANAJEMEN PLAYLIST MUSIK (OOP)         ");
        System.out.println("====================================================");

        // 1. Demonstrasi Polymorphism menggunakan array bertipe parent class User
        System.out.println("\n[1] Verifikasi Hak Akses Pengguna (Polymorphism)");
        User[] daftarUser = { admin, member };
        for (User user : daftarUser) {
            user.tampilkanAkses();
        }

        // 2. Aktivitas Admin: menambahkan lagu ke array dan menampilkan daftar lagu
        System.out.println("\n[2] Aktivitas Admin: Menambahkan Lagu ke Playlist");
        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu, new Lagu("Monokrom", "Tulus", 3.55));
        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu, new Lagu("Separuh Aku", "NOAH", 4.48));
        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu, new Lagu("Sial", "Mahalini", 4.05));
        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu, new Lagu("Evaluasi", "Hindia", 3.24));
        admin.lihatDaftarLagu(playlist, jumlahLagu);

        // 3. Aktivitas Member: melihat daftar lagu, mencari lagu berdasarkan judul, dan menghitung rata-rata durasi
        System.out.println("\n[3] Aktivitas Member: Menelusuri & Mencari Lagu");
        member.lihatDaftarLagu(playlist, jumlahLagu);
        member.cariLagu(playlist, jumlahLagu, "Monokrom");
        member.cariLagu(playlist, jumlahLagu, "Hati-Hati di Jalan");

        double rataRata = member.hitungRataRataDurasi(playlist, jumlahLagu);
        System.out.printf("%nRata-rata durasi seluruh lagu (%d lagu): %.2f menit%n", jumlahLagu, rataRata);
    }
}
