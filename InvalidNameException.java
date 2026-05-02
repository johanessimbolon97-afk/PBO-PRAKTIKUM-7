// Ini adalah "alarm khusus" buat kalau nama yang diisi kosong
// Wajib extends Exception biar Java tau ini adalah sebuah error
public class InvalidNameException extends Exception {

    // Bikin pintu masuk buat nerima pesan errornya nanti
    public InvalidNameException(String pesanError) {

        // Kirim pesan error ke induknya (class Exception) biar bisa disimpan
        super(pesanError);
    }
}