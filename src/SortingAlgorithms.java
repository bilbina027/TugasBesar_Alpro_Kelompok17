public class SortingAlgorithms {

    // Class pembantu untuk menyimpan jumlah perbandingan
    public static class SortResult {
        public long comparisons;

        public SortResult(long comparisons) {
            this.comparisons = comparisons;
        }
    }

    // ===================== SELECTION SORT (Ascending) =====================
    public static SortResult selectionSort(int[] arr) {
        long comparisons = 0;
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++; // Menghitung setiap perbandingan dua elemen
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                int temp = arr[minIdx];
                arr[minIdx] = arr[i];
                arr[i] = temp;
            }
        }
        return new SortResult(comparisons);
    }

    // ===================== QUICK SORT (Ascending - Mid Pivot) =====================
    public static SortResult quickSort(int[] arr) {
        long[] comparisons = {0}; // Menggunakan array 1 elemen agar bisa diubah dalam rekursi
        quickSortHelper(arr, 0, arr.length - 1, comparisons);
        return new SortResult(comparisons[0]);
    }

    private static void quickSortHelper(int[] arr, int low, int high, long[] comparisons) {
        if (low < high) {
            int pivotIndex = partitionHoare(arr, low, high, comparisons);
            quickSortHelper(arr, low, pivotIndex, comparisons);
            quickSortHelper(arr, pivotIndex + 1, high, comparisons);
        }
    }

    private static int partitionHoare(int[] arr, int low, int high, long[] comparisons) {
        int pivot = arr[low + (high - low) / 2]; // Pivot elemen tengah (aman untuk sorted data)
        int i = low - 1;
        int j = high + 1;

        while (true) {
            do {
                i++;
                comparisons[0]++; // Perbaikan: tambahkan [0]
            } while (arr[i] < pivot);

            do {
                j--;
                comparisons[0]++; // Perbaikan: tambahkan [0]
            } while (arr[j] > pivot);

            if (i >= j) {
                return j;
            }

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
}