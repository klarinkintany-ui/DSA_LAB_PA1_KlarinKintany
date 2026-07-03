import java.util.Arrays;


public class ArrayOperations {

    /**
     * Traversal: menampilkan seluruh isi array ke konsol.
     */
    public static void traversal(int[] arr) {
        System.out.println("Array Traversal: " + Arrays.toString(arr));
    }

    /**
     * Mengembalikan representasi String dari array (dipakai untuk laporan/logging
     * tanpa langsung mencetak ke System.out).
     */
    public static String toDisplayString(int[] arr) {
        return Arrays.toString(arr);
    }

    /**
     * Linear Search: mencari nilai target secara berurutan dari indeks 0.
     * @return indeks elemen jika ditemukan, -1 jika tidak ditemukan
     */
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
        * Binary Search: mencari nilai target dalam array yang DIJAMIN sudah terurut.
     * @return indeks elemen pada array HASIL PENGURUTAN jika ditemukan, -1 jika tidak
     */
    public static int binarySearch(int[] arr, int target) {
        int[] sorted = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sorted);
        return binarySearchSorted(sorted, target);
    }

    /**
     * Binary Search murni pada array yang DIJAMIN sudah terurut.
     * Kompleksitas waktu : O(log n)
     */
    public static int binarySearchSorted(int[] sortedArr, int target) {
        int low = 0;
        int high = sortedArr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2; // mencegah overflow dibanding (low+high)/2
            if (sortedArr[mid] == target) {
                return mid;
            } else if (sortedArr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    /**
     * @throws IndexOutOfBoundsException jika index di luar rentang [0, arr.length]
     */
    public static int[] insert(int[] arr, int index, int value) {
        if (index < 0 || index > arr.length) {
            throw new IndexOutOfBoundsException(
                "Indeks penyisipan tidak valid: " + index + " (ukuran array: " + arr.length + ")");
        }

        int[] result = new int[arr.length + 1];

        System.arraycopy(arr, 0, result, 0, index);              // salin elemen sebelum indeks
        result[index] = value;                                    // sisipkan nilai baru
        System.arraycopy(arr, index, result, index + 1, arr.length - index); // salin sisanya

        return result;
    }

    /**
     * Penghapusan elemen pada indeks tertentu dari array.
     * Membuat array baru dengan ukuran -1, menggunakan System.arraycopy().
     *
     * Kompleksitas waktu : O(n)
     * Kompleksitas ruang  : O(n) - array baru
     *
     * @throws IndexOutOfBoundsException jika index di luar rentang [0, arr.length-1]
     */
    public static int[] delete(int[] arr, int index) {
        if (index < 0 || index >= arr.length) {
            throw new IndexOutOfBoundsException(
                "Indeks penghapusan tidak valid: " + index + " (ukuran array: " + arr.length + ")");
        }

        int[] result = new int[arr.length - 1];

        System.arraycopy(arr, 0, result, 0, index);                              // sebelum indeks
        System.arraycopy(arr, index + 1, result, index, arr.length - index - 1); // setelah indeks, digeser kiri

        return result;
    }

    /**
     * Update / mengganti nilai pada indeks tertentu.
     * Kompleksitas waktu: O(1)
     */
    public static void update(int[] arr, int index, int value) {
        if (index < 0 || index >= arr.length) {
            throw new IndexOutOfBoundsException("Indeks update tidak valid: " + index);
        }
        arr[index] = value;
    }

    /**
     * Mengecek apakah array dalam keadaan terurut menaik (ascending).
     */
    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Membuat salinan (deep copy untuk tipe primitif) dari array.
     */
    public static int[] copy(int[] arr) {
        return Arrays.copyOf(arr, arr.length);
    }
}
