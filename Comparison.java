import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;

public class Comparison {

    private static final int TRIALS = 20;
    private static final int WARMUP_TRIALS = 5;

    /** Struktur sederhana untuk menyimpan satu baris hasil perbandingan. */
    static class ResultRow {
        String operation;
        double arrayMs;
        double arrayListMs;

        ResultRow(String operation, double arrayMs, double arrayListMs) {
            this.operation = operation;
            this.arrayMs = arrayMs;
            this.arrayListMs = arrayListMs;
        }
    }

    /**
     * Menjalankan seluruh perbandingan untuk satu ukuran data tertentu.
     * @return daftar baris hasil (untuk keperluan ekspor CSV / grafik)
     */
    public static ArrayList<ResultRow> run(int size) {
        ArrayList<ResultRow> rows = new ArrayList<>();

        int[] baseArray = generateRandomArray(size);
        ArrayList<Integer> baseList = toArrayList(baseArray);
        int target = baseArray[size / 2]; // nilai yang dijamin ada di dalam data

        System.out.println("\n=== Perbandingan Kinerja (ukuran data = " + size + " elemen, "
            + TRIALS + " trial per operasi) ===");
        System.out.printf(Locale.US, "%-25s | %-18s | %-18s | %-10s%n",
            "Operasi", "Array (ms)", "ArrayList (ms)", "Lebih cepat");
        System.out.println("-".repeat(80));

        double arrTraversal = measure(WARMUP_TRIALS, TRIALS, () -> {
            for (int v : baseArray) { /* iterasi murni */ }
        });
        double listTraversal = measure(WARMUP_TRIALS, TRIALS, () -> {
            for (int v : baseList) { /* iterasi murni */ }
        });
        addRow(rows, "Traversal", arrTraversal, listTraversal);

        double arrSearch = measure(WARMUP_TRIALS, TRIALS, () -> ArrayOperations.linearSearch(baseArray, target));
        double listSearch = measure(WARMUP_TRIALS, TRIALS, () -> ArrayListOperations.search(baseList, target));
        addRow(rows, "Pencarian (linear)", arrSearch, listSearch);

        double arrBinarySearch = measure(WARMUP_TRIALS, TRIALS, () -> ArrayOperations.binarySearch(baseArray, target));
        addRow(rows, "Pencarian (binary, Array)", arrBinarySearch, Double.NaN);

        double arrInsert = measure(WARMUP_TRIALS, TRIALS, () -> ArrayOperations.insert(baseArray, size / 2, 999));
        double listInsert = measure(WARMUP_TRIALS, TRIALS, () -> {
            ArrayList<Integer> tmp = toArrayList(baseArray);
            ArrayListOperations.insert(tmp, size / 2, 999);
        });
        addRow(rows, "Penyisipan (tengah)", arrInsert, listInsert);

        double arrDelete = measure(WARMUP_TRIALS, TRIALS, () -> ArrayOperations.delete(baseArray, size / 2));
        double listDelete = measure(WARMUP_TRIALS, TRIALS, () -> {
            ArrayList<Integer> tmp = toArrayList(baseArray);
            ArrayListOperations.removeByIndex(tmp, size / 2);
        });
        addRow(rows, "Penghapusan (tengah)", arrDelete, listDelete);

        double arrSort = measure(WARMUP_TRIALS, TRIALS, () -> {
            int[] tmp = ArrayOperations.copy(baseArray);
            java.util.Arrays.sort(tmp);
        });
        double listSort = measure(WARMUP_TRIALS, TRIALS, () -> {
            ArrayList<Integer> tmp = toArrayList(baseArray);
            ArrayListOperations.sort(tmp);
        });
        addRow(rows, "Pengurutan (sort)", arrSort, listSort);

        for (ResultRow r : rows) {
            String faster = Double.isNaN(r.arrayListMs) ? "-"
                : (r.arrayMs <= r.arrayListMs ? "Array" : "ArrayList");
            System.out.printf(Locale.US, "%-25s | %-18.5f | %-18s | %-10s%n",
                r.operation, r.arrayMs,
                Double.isNaN(r.arrayListMs) ? "-" : String.format(Locale.US, "%.5f", r.arrayListMs),
                faster);
        }

        printAsciiChart(rows);

        return rows;
    }

    private static void addRow(ArrayList<ResultRow> rows, String op, double a, double b) {
        rows.add(new ResultRow(op, a, b));
    }

    
    private static double measure(int warmup, int trials, Runnable operation) {
        for (int i = 0; i < warmup; i++) {
            operation.run();
        }
        long total = 0;
        for (int i = 0; i < trials; i++) {
            long start = System.nanoTime();
            operation.run();
            long end = System.nanoTime();
            total += (end - start);
        }
        return (total / (double) trials) / 1_000_000.0; // konversi ns -> ms
    }

   
    private static void printAsciiChart(ArrayList<ResultRow> rows) {
        System.out.println("\nGrafik sederhana (panjang batang relatif terhadap waktu eksekusi):");

        double maxVal = 0.0001;
        for (ResultRow r : rows) {
            maxVal = Math.max(maxVal, r.arrayMs);
            if (!Double.isNaN(r.arrayListMs)) {
                maxVal = Math.max(maxVal, r.arrayListMs);
            }
        }

        int maxBarLength = 40;
        for (ResultRow r : rows) {
            int barArr = (int) Math.round((r.arrayMs / maxVal) * maxBarLength);
            System.out.printf(Locale.US, "%-22s [Array]     %s %.5f ms%n",
                r.operation, "#".repeat(Math.max(barArr, 1)), r.arrayMs);

            if (!Double.isNaN(r.arrayListMs)) {
                int barList = (int) Math.round((r.arrayListMs / maxVal) * maxBarLength);
                System.out.printf(Locale.US, "%-22s [ArrayList] %s %.5f ms%n",
                    "", "#".repeat(Math.max(barList, 1)), r.arrayListMs);
            }
        }
    }

    
    public static void exportToCsv(String filename, java.util.Map<Integer, ArrayList<ResultRow>> resultsBySize) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("Ukuran Data,Operasi,Array (ms),ArrayList (ms)\n");
            for (var entry : resultsBySize.entrySet()) {
                int size = entry.getKey();
                for (ResultRow r : entry.getValue()) {
                    String listVal = Double.isNaN(r.arrayListMs) ? "" : String.format(Locale.US, "%.5f", r.arrayListMs);
                    writer.write(size + "," + r.operation + "," + String.format(Locale.US, "%.5f", r.arrayMs) + "," + listVal + "\n");
                }
            }
            System.out.println("\nHasil perbandingan berhasil diekspor ke: " + filename);
        } catch (IOException e) {
            System.err.println("Gagal menulis file CSV: " + e.getMessage());
        }
    }

    private static int[] generateRandomArray(int size) {
        Random rand = new Random(42); // seed tetap agar hasil dapat direproduksi (reproducible benchmark)
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(size * 10 + 1);
        }
        return arr;
    }

    private static ArrayList<Integer> toArrayList(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>(arr.length);
        for (int v : arr) {
            list.add(v);
        }
        return list;
    }
}
