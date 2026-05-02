// Ini adalah "alarm khusus" buat kalau umur yang diisi ga masuk syarat kampus
// Wajib extends Exception biar Java tau ini adalah sebuah error
public class InvalidAgeException extends Exception {

    // Bikin pintu masuk buat nerima pesan errornya nanti
    public InvalidAgeException(String pesanError) {

        // Kirim pesan error ke induknya (class Exception) biar bisa disimpan
        super(pesanError);
    }
}