import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Class Helper untuk membaca file CSV data set menjadi array bentuk Produk
public class PembacaCSV {

    static Produk[] baca(String lokasi) throws IOException {
        List<String> baris = Files.readAllLines(Path.of(lokasi));
        List<String> judul = pecah(baris.get(0).replace("\uFEFF", ""));

        int id = cariKolom(judul, "Product_ID");
    }

    private static List<String> pecah(String baris) {
        List<String> kolom = new ArrayList<>();
        StringBuilder isi = new StringBuilder();
        boolean dalamKutip = false;
        for (char c : baris.toCharArray()) {
            if (c == '"') {
                dalamKutip = !dalamKutip;
            } else if (c == ',' && !dalamKutip) {
                kolom.add(isi.toString().trim());
                isi.setLength(0);
            } else {
                isi.append(c);
            }
        }
        kolom.add(isi.toString().trim());
        return kolom;
    }

    private static int cariKolom(List<String> judul, String... pilihanNama) {
        for (int i = 0; i < judul.size(); i++) {
            for (String nama : pilihanNama) {
                if (judul.get(i).equalsIgnoreCase(nama)) {
                    return i;
                }
            }
        }
        throw new IllegalArgumentException("Kolom " + pilihanNama[0] + " tidak ditemukan di CSV!");
    }
}
