import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;

public class Benchmark {
    static final int[] UKURAN = {100, 200, 400, 600, 800, 1000, 5000, 10000, 50000, 100000};

    static void jalankan(Produk[] dataset, AlgoritmaUrut[] algoritma, String berkasHasil) throws IOException {
        pemanasan(dataset, algoritma);
        try (PrintWriter tulis = new PrintWriter(berkasHasil)) {
            tulis.println("skenario,n,algoritma,waktu_ms,perbandingan");
            for (int s = 0; s < PenyiapData.SKENARIO.length; s++) {
                System.out.println("\n" + PenyiapData.SKENARIO[s]);
                System.out.printf("%8s %-15s %14s %16s%n", "n", "Algoritma", "Waktu (ms)", "Perbandingan");
                for (int n : UKURAN) {
                    Produk[] data = PenyiapData.siapkan(dataset, n, s);
                    for (AlgoritmaUrut a : algoritma) {
                        ukur(a, data, s, tulis);
                    }
                }
            }
        }
        System.out.println("\nHasil disimpan di " + berkasHasil);
    }

    private static void ukur(AlgoritmaUrut a, Produk[] data, int skenario, PrintWriter tulis) {
        int ulang = data.length <= 1000 ? 51 : data.length <= 10000 ? 11 : 3;
        double[] waktu = new double[ulang];
        long perbandingan = 0;
        for (int u = 0; u < ulang; u++) {
            Produk[] salinan = data.clone();
            long mulai = System.nanoTime();
            perbandingan = a.urutkan(salinan);
            long selesai = System.nanoTime();
            waktu[u] = (selesai - mulai) / 1_000_000.0;
            if (!sudahUrut(salinan)) {
                throw new IllegalStateException(a.nama() + " gagal mengurutkan data");
            }
        }
        double median = median(waktu);
        System.out.printf("%8d %-15s %14.4f %16d%n", data.length, a.nama(), median, perbandingan);
        tulis.printf(Locale.US, "%s,%d,%s,%.4f,%d%n",
                PenyiapData.SKENARIO[skenario], data.length, a.nama(), median, perbandingan);
    }

    private static void pemanasan(Produk[] dataset, AlgoritmaUrut[] algoritma) {
        System.out.println("Pemanasan...");
        for (int u = 0; u < 2000; u++) {
            Produk[] data = PenyiapData.siapkan(dataset, 1000, u % 3);
            for (AlgoritmaUrut a : algoritma) {
                a.urutkan(data.clone());
            }
        }
    }

    static boolean sudahUrut(Produk[] data) {
        for (int i = 1; i < data.length; i++) {
            if (data[i - 1].stok > data[i].stok) {
                return false;
            }
        }
        return true;
    }

    private static double median(double[] nilai) {
        for (int i = 1; i < nilai.length; i++) {
            double kunci = nilai[i];
            int j = i - 1;
            while (j >= 0 && nilai[j] > kunci) {
                nilai[j + 1] = nilai[j];
                j--;
            }
            nilai[j + 1] = kunci;
        }
        return nilai[nilai.length / 2];
    }
}