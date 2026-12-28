public class MergeSort implements AlgoritmaUrut {
    @Override
    public String nama() {
        return "Merge Sort";
    }

    @Override
    public long urutkan(Produk[] data) {
        Produk[] bantu = new Produk[data.length];
        return mergeSort(data, bantu, 0, data.length - 1);
    }

    private long mergeSort(Produk[] data, Produk[] bantu, int kiri, int kanan) {
        // Rekursi berhenti ketika potongan array tinggal 0 atau 1 elemen karena pasti sudah urut
        if (kiri >= kanan) {
            return 0;
        }
        int tengah = (kiri + kanan) / 2;
        long c1 = mergeSort(data, bantu, kiri, tengah);
        long c2 = mergeSort(data, bantu, tengah + 1, kanan);
        long c3 = gabung(data, bantu, kiri, tengah, kanan);
        return c1 + c2 + c3;
    }

    private long gabung(Produk[] data, Produk[] bantu, int kiri, int tengah, int kanan) {
        long perbandingan = 0;
        int i = kiri;
        int j = tengah + 1;
        int k = kiri;
        while (i <= tengah && j <= kanan) {
            perbandingan++;
            if (data[i].stok <= data[j].stok) {
                bantu[k++] = data[i++];
            } else {
                bantu[k++] = data[j++];
            }
        }
        while (i <= tengah) {
            bantu[k++] = data[i++];
        }
        while (j <= kanan) {
            bantu[k++] = data[j++];
        }
        for (k = kiri; k <= kanan; k++) {
            data[k] = bantu[k];
        }
        return perbandingan;
    }
}