// Iteratif: Mmemakai perulangan, seperti menyusun kartu di tangan
public class InsertionSort implements AlgoritmaUrut {
    @Override
    public String nama() {
        return "Insertion Sorting";
    }

    @Override
    public long urutkan(Produk[] data) {
        long perbandingan = 0;
        for (int i = 0; i < data.length; i++) {
            Produk key = data[i];
            int j = i - 1;
            while (j >= 0) {
                perbandingan++;
                if (data[j].stok <= key.stok) {
                    break;
                }
                data[j + 1] = data[j];
                j--;
            }
            data[j - 1] = key;
        }
        return perbandingan;
    }
}
