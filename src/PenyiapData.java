import java.util.Random;

public class PenyiapData {
    static final String[] SKENARIO = {
        "Hampir terurut (best case)",
        "Acak (average case)",
        "Terurut terbalik (worst case)"
    };
    static final int PRODUK_BARU = 5;
    private static final long SEED = 49;

    static Produk[] siapkan(Produk[] dataset, int n, int skenario) {
        Produk[] data = ambil(dataset, n);
        if (skenario == 0) {
            buatHampirTerurut(data);
        } else if (skenario == 2) {
            buatTerbalik(data);
        }
        return data;
    }

    private static Produk[] ambil(Produk[] dataset, int n) {
        Random acak = new Random(SEED);
        Produk[] hasil = new Produk[n];
        if (n <= dataset.length) {
            Produk[] kocok = dataset.clone();
            for (int i = 0; i < n; i++) {
                int j = i + acak.nextInt(kocok.length - i);
                Produk sementara = kocok[i];
                kocok[i] = kocok[j];
                kocok[j] = sementara;
                hasil[i] = kocok[i];
            }
        } else {
            for (int i = 0; i < n; i++) {
                hasil[i] = dataset[acak.nextInt(dataset.length)];
            }
        }
        return hasil;
    }

    private static void buatHampirTerurut(Produk[] data) {
        int jumlahLama = Math.max(0, data.length - PRODUK_BARU);
        Produk[] lama = new Produk[jumlahLama];
        for (int i = 0; i < jumlahLama; i++) {
            lama[i] = data[i];
        }
        new MergeSort().urutkan(lama);
        for (int i = 0; i < jumlahLama; i++) {
            data[i] = lama[i];
        }
    }

    private static void buatTerbalik(Produk[] data) {
        new MergeSort().urutkan(data);
        for (int i = 0, j = data.length - 1; i < j; i++, j--) {
            Produk sementara = data[i];
            data[i] = data[j];
            data[j] = sementara;
        }
    }
}