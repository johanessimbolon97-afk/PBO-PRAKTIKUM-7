// Ini bagian backend, tugasnya cuma ngurus logika pendaftaran
public class StudentRegistration {

    // "throws" di sini artinya: "awas! method ini bisa ngelempar 2 jenis bom error"
    // Biarkan si Main yang nanggep bomnya, bukan disini
    public void register(String nama, int umur) throws InvalidNameException, InvalidAgeException {

        // CEK 1: Kalau nama kosong, langsung lempar bom InvalidNameException!
        if (nama.isEmpty()) {
            // THROW: Bom meledak karena nama yang diisi kosong/tidak ada
            throw new InvalidNameException("Nama tidak boleh kosong!");
        }

        // CEK 2: Kalau umur di bawah 16 atau di atas 60, lempar bom InvalidAgeException!
        if (umur < 16 || umur > 60) {
            // THROW: Bom meledak karena umur di bawah 16 atau di atas 60, tidak memenuhi syarat
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!");
        }

        // Kalau lolos semua cek di atas, baru deh tampilkan pesan sukses
        System.out.println("Pendaftaran Mahasiswa " + nama + " Berhasil!");
    }
}