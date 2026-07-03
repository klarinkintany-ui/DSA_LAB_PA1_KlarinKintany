import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


public class ArrayListOperations {

    /**
     * Traversal: menampilkan seluruh isi ArrayList ke konsol.
     */
    public static void traversal(ArrayList<Integer> list) {
        System.out.println("ArrayList Traversal: " + list);
    }

    /**
     * Menambahkan elemen ke akhir ArrayList.
     * Kompleksitas waktu: O(1) amortized.
     */
    public static void add(ArrayList<Integer> list, int value) {
        list.add(value);
    }

    /**
     * Menyisipkan elemen pada indeks tertentu di ArrayList.
     * Kompleksitas waktu: O(n) karena elemen setelah indeks digeser.
     *
     * @throws IndexOutOfBoundsException jika index di luar rentang [0, size]
     */
    public static void insert(ArrayList<Integer> list, int index, int value) {
        list.add(index, value);
    }

    /**
     * Menghapus elemen berdasarkan NILAI (kemunculan pertama).
     * Menggunakan Integer.valueOf() agar overload remove(Object) yang
     * dipanggil, bukan remove(int index).
     *
     * @return true jika elemen ditemukan dan berhasil dihapus
     */
    public static boolean removeByValue(ArrayList<Integer> list, int value) {
        return list.remove(Integer.valueOf(value));
    }

    /**
     * Menghapus elemen berdasarkan INDEKS.
     * @return nilai elemen yang dihapus
     */
    public static Integer removeByIndex(ArrayList<Integer> list, int index) {
        return list.remove(index);
    }

    /**
     * Pencarian elemen dalam ArrayList (linear search via indexOf()).
     * Kompleksitas waktu: O(n)
     *
     * @return indeks elemen, atau -1 jika tidak ditemukan
     */
    public static int search(ArrayList<Integer> list, int target) {
        return list.indexOf(target);
    }

    /**
     * Mengecek apakah suatu nilai ada di dalam ArrayList.
     */
    public static boolean contains(ArrayList<Integer> list, int target) {
        return list.contains(target);
    }

    /**
     * Mengurutkan elemen dalam ArrayList secara ascending
     * menggunakan Collections.sort(). Kompleksitas waktu: O(n log n)
     */
    public static void sort(ArrayList<Integer> list) {
        Collections.sort(list);
    }

    /**
     * Mengurutkan elemen dalam ArrayList secara descending.
     */
    public static void sortDescending(ArrayList<Integer> list) {
        list.sort(Comparator.reverseOrder());
    }

    /**
     * Update / mengganti nilai pada indeks tertentu.
     * Kompleksitas waktu: O(1)
     */
    public static void update(ArrayList<Integer> list, int index, int value) {
        list.set(index, value);
    }

    /**
     * Mengosongkan seluruh isi ArrayList.
     */
    public static void clear(ArrayList<Integer> list) {
        list.clear();
    }
}
