import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PembacaCSV {

    static Produk[] baca(String lokasi) throws IOException {
        List<String> baris = Files.readAllLines(Path.of(lokasi));
        List<String> judul = pecah(baris.get(0).replace("\uFEFF", ""));

        int id = cariKolom(judul, "Product_ID");
        int nama = cariKolom(judul, "Product_Name");
        int kategori = cariKolom(judul, "Catagory", "Category");
        int supplier = cariKolom(judul, "Supplier_Name");
        int stok = cariKolom(judul, "Stock_Quantity");
        int batas = cariKolom(judul, "Reorder_Level");

        List<Produk> hasil = new ArrayList<>();
        for (int b = 1; b < baris.size(); b++) {
            if (baris.get(b).isBlank()) {
                continue;
            }
            List<String> k = pecah(baris.get(b));
            String namaKategori = k.get(kategori).isEmpty() ? "(kosong)" : k.get(kategori);
            hasil.add(new Produk(k.get(id), k.get(nama), namaKategori, k.get(supplier), Integer.parseInt(k.get(stok)),
                    Integer.parseInt(k.get(batas))));
        }
        return hasil.toArray(new Produk[0]);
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
        throw new IllegalArgumentException("Kolom " + pilihanNama[0] + " tidak ditemukan di CSV");
    }
}