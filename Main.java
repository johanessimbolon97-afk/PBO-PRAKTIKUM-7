// Ini bagian UI / tampilan, tugasnya manggil sistem dan nanggep kalau ada error
public class Main {

    public static void main(String[] args) {

        // Bikin objek dari class StudentRegistration dulu buat dipake
        StudentRegistration sistem = new StudentRegistration();

        // ========== UJI COBA 1: Nama & umur normal, harusnya SUKSES ==========
        System.out.println("--- UJI COBA 1: Data Normal ---");
        try {
            // Ini aman, data valid semua
            sistem.register("JepTHESKY", 20);

        // Jaring 1: Tangkap kalau ada bom nama kosong
        } catch (InvalidNameException e) {
            System.out.println("ERROR NAMA: " + e.getMessage());

        // Jaring 2: Tangkap kalau ada bom umur ga valid
        } catch (InvalidAgeException e) {
            System.out.println("ERROR UMUR: " + e.getMessage());
        }

        // ========== UJI COBA 2: Nama kosong, harusnya KENA bom InvalidNameException ==========
        System.out.println("\n--- UJI COBA 2: Nama Kosong ---");
        try {
            // Nama dikosongkan, bom bakal meledak di dalam StudentRegistration!
            sistem.register("", 21);

        // Jaring 1: Tangkap kalau ada bom nama kosong
        } catch (InvalidNameException e) {
            System.out.println("ERROR NAMA: " + e.getMessage());

        // Jaring 2: Tangkap kalau ada bom umur ga valid
        } catch (InvalidAgeException e) {
            System.out.println("ERROR UMUR: " + e.getMessage());
        }

        // ========== UJI COBA 3: Umur 14, harusnya KENA bom InvalidAgeException ==========
        System.out.println("\n--- UJI COBA 3: Umur Terlalu Muda ---");
        try {
            // Umur 14 di bawah batas minimal 16, bom bakal meledak!
            sistem.register("Siti Rahayu", 14);

        // Jaring 1: Tangkap kalau ada bom nama kosong
        } catch (InvalidNameException e) {
            System.out.println("ERROR NAMA: " + e.getMessage());

        // Jaring 2: Tangkap kalau ada bom umur ga valid
        } catch (InvalidAgeException e) {
            System.out.println("ERROR UMUR: " + e.getMessage());
        }
    }
}