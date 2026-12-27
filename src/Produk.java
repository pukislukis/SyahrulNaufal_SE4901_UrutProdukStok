public class Produk {
    final String id;
    final String nama;
    final String kategori;
    final String supplier;
    final int stok;
    final int batasRestock; // stok <= batas ini, produk perlu dipesan lagi.

    Produk(String id, String kategori, String supplier,
            int stok, int batasRestock) {
        this.id = id;
        this.nama = nama;
        this.kategori = kategori;
        this.supplier = supplier;
        this.stok = stok;
        this.batasRestock = batasRestock;
    }

    boolean perluRestock() {
        return stok <= batasRestock;
    }

}