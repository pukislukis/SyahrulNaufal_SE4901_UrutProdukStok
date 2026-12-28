import java.io.IOException;
import java.util.Scanner;

public class Main {
    static final String BERKAS_DATA = "data/Grocery_Inventory_and_Sales_Dataset.csv";
    static final String BERKAS_HASIL = "hasil/hasil_benchmark.csv";
    static final AlgoritmaUrut[] ALGORITMA = { new InsertionSort(), new MergeSort() };
    static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
        Produk[] dataset = PembacaCSV.baca(BERKAS_DATA);
        System.out.println("=== INVENTORI MINIMARKET: URUTKAN PRODUK BERDASARKAN STOK ===");
        System.out.println(dataset.length + " produk dimuat dari dataset.");
        while (true) {
            System.out.println("\n1. Urutkan produk (pilih satu algoritma)");
            System.out.println("2. Bandingkan kedua algoritma");
            System.out.println("3. Jalankan benchmark lengkap");
            System.out.println("0. Keluar");
            int pilihan = bacaAngka("Pilih menu: ", 0, 3);
            if (pilihan == 0) {
                return;
            } else if (pilihan == 1) {
                menuUrutkan(dataset);
            } else if (pilihan == 2) {
                menuBandingkan(dataset);
            } else {
                Benchmark.jalankan(dataset, ALGORITMA, BERKAS_HASIL);
            }
        }
    }

    private static void menuUrutkan(Produk[] dataset) {
        for (int i = 0; i < ALGORITMA.length; i++) {
            System.out.println(" " + (i + 1) + ". " + ALGORITMA[i].nama());
        }
        AlgoritmaUrut algoritma = ALGORITMA[bacaAngka("Pilih algoritma: ", 1, ALGORITMA.length) - 1];
        Produk[] data = pilihData(dataset);
        urutkanDanLaporkan(algoritma, data);
        tampilkan(data, 10);
    }

    private static void menuBandingkan(Produk[] dataset) {
        Produk[] data = pilihData(dataset);
        for (AlgoritmaUrut algoritma : ALGORITMA) {
            urutkanDanLaporkan(algoritma, data.clone());
        }
    }

    private static Produk[] pilihData(Produk[] dataset) {
        int n = bacaAngka("Jumlah produk (1-100000): ", 1, 100000);
        for (int i = 0; i < PenyiapData.SKENARIO.length; i++) {
            System.out.println(" " + (i + 1) + ". " + PenyiapData.SKENARIO[i]);
        }
        int skenario = bacaAngka("Pilih kondisi data: ", 1, 3) - 1;
        return PenyiapData.siapkan(dataset, n, skenario);
    }

    private static void urutkanDanLaporkan(AlgoritmaUrut algoritma, Produk[] data) {
        long mulai = System.nanoTime();
        long perbandingan = algoritma.urutkan(data);
        long selesai = System.nanoTime();
        System.out.printf("%n%-15s | n = %d | waktu = %.4f ms | perbandingan = %d%n",
                algoritma.nama(), data.length, (selesai - mulai) / 1_000_000.0, perbandingan);
    }

    private static void tampilkan(Produk[] data, int maksimum) {
        System.out.println("\nProduk dengan stok paling sedikit:");
        System.out.printf("%-4s %-13s %-22s %-22s %-16s %5s %s%n",
                "No", "ID", "Nama", "Kategori", "Supplier", "Stok", "Status");
        for (int i = 0; i < data.length && i < maksimum; i++) {
            Produk p = data[i];
            System.out.printf("%-4d %-13s %-22s %-22s %-16s %5d %s%n",
                    i + 1, p.id, p.nama, p.kategori, p.supplier, p.stok,
                    p.perluRestock() ? "PERLU RESTOCK" : "aman");
        }
    }

    private static int bacaAngka(String pesan, int min, int maks) {
        while (true) {
            System.out.print(pesan);
            String teks = INPUT.nextLine().trim();
            try {
                int angka = Integer.parseInt(teks);
                if (angka >= min && angka <= maks) {
                    return angka;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Masukkan angka " + min + " sampai " + maks + ".");
        }
    }
}