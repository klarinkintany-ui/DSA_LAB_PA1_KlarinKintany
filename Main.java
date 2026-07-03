import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;


public class Main {

    public static void main(String[] args) {

        demoOperasiDasar();
        demoPenangananError();

        System.out.println("\n===== PERBANDINGAN KINERJA ARRAY VS ARRAYLIST =====");

        // Ukuran data uji: kecil, menengah, besar, dan sangat besar
        int[] testSizes = {10, 100, 1000, 10000};
        Map<Integer, ArrayList<Comparison.ResultRow>> resultsBySize = new LinkedHashMap<>();

        for (int size : testSizes) {
            ArrayList<Comparison.ResultRow> rows = Comparison.run(size);
            resultsBySize.put(size, rows);
        }

        Comparison.exportToCsv("hasil_perbandingan.csv", resultsBySize);

        System.out.println("\nSelesai. Lihat tabel & grafik di atas, atau buka file CSV untuk analisis lanjutan.");
    }

    private static void demoOperasiDasar() {
        System.out.println("===== OPERASI ARRAY & ARRAYLIST =====\n");

        int[] array = {10, 20, 30, 40, 50};
        ArrayList<Integer> arrayList = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));

        // --- Traversal ---
        ArrayOperations.traversal(array);
        ArrayListOperations.traversal(arrayList);
        System.out.println();

        // --- Pencarian (linear search) ---
        int target = 30;
        int idxArray = ArrayOperations.linearSearch(array, target);
        int idxList = ArrayListOperations.search(arrayList, target);
        System.out.println("Pencarian " + target + " dalam Array: Ditemukan di indeks " + idxArray);
        System.out.println("Pencarian " + target + " dalam ArrayList: Ditemukan di indeks " + idxList);

        // --- Pencarian (binary search) ---
        int idxBinary = ArrayOperations.binarySearch(array, target);
        System.out.println("Pencarian (binary search) " + target + " dalam Array terurut: ditemukan di indeks " + idxBinary);
        System.out.println();

        // --- Penyisipan ---
        array = ArrayOperations.insert(array, 2, 25);
        ArrayListOperations.insert(arrayList, 2, 25);
        System.out.println("Array setelah penyisipan elemen 25: " + Arrays.toString(array));
        System.out.println("ArrayList setelah penyisipan elemen 25: " + arrayList);
        System.out.println();

        // --- Penghapusan ---
        array = ArrayOperations.delete(array, 2);
        ArrayListOperations.removeByIndex(arrayList, 2);
        System.out.println("Array setelah penghapusan indeks 2: " + Arrays.toString(array));
        System.out.println("ArrayList setelah penghapusan indeks 2: " + arrayList);
        System.out.println();

        // --- Update ---
        ArrayOperations.update(array, 0, 100);
        ArrayListOperations.update(arrayList, 0, 100);
        System.out.println("Array setelah update indeks 0 menjadi 100: " + Arrays.toString(array));
        System.out.println("ArrayList setelah update indeks 0 menjadi 100: " + arrayList);
        System.out.println();

        // --- Pengurutan ArrayList ---
        ArrayList<Integer> unsorted = new ArrayList<>(Arrays.asList(40, 10, 30, 50, 20));
        System.out.println("ArrayList sebelum diurutkan: " + unsorted);
        ArrayListOperations.sort(unsorted);
        System.out.println("ArrayList setelah diurutkan (ascending): " + unsorted);
        ArrayListOperations.sortDescending(unsorted);
        System.out.println("ArrayList setelah diurutkan (descending): " + unsorted);
    }

    private static void demoPenangananError() {
        System.out.println("\n=====PENANGANAN ERROR (INDEKS TIDAK VALID) =====");
        int[] array = {1, 2, 3};

        try {
            ArrayOperations.insert(array, 10, 99); // indeks di luar batas
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Berhasil ditangani saat penyisipan: " + e.getMessage());
        }

        try {
            ArrayOperations.delete(array, -1); // indeks negatif
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Berhasil ditangani saat penghapusan: " + e.getMessage());
        }

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3));
        try {
            ArrayListOperations.removeByIndex(list, 10); // indeks di luar batas
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Berhasil ditangani saat penghapusan ArrayList: " + e.getMessage());
        }
    }
}
