public class InsertionSort implements AlgoritmaUrut {

    @Override
    public String nama() {
        return "Insertion Sort";
    }

    @Override
    public long urutkan(Produk[] data) {
        long perbandingan = 0;

        for (int i = 1; i < data.length; i++) {
            Produk kunci = data[i];
            int j = i - 1;

            while (j >= 0) {
                perbandingan++;
                if (data[j].stok <= kunci.stok) {
                    break;
                }
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = kunci;
        }
        return perbandingan;
    }
}