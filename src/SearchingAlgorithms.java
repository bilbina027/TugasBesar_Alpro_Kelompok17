public class SearchingAlgorithms {

    // Class pembantu untuk menyimpan indeks ditemukan dan jumlah perbandingan
    public static class SearchResult {
        public int index;
        public long comparisons;

        public SearchResult(int index, long comparisons) {
            this.index = index;
            this.comparisons = comparisons;
        }
    }

    // ===================== FIBONACCI SEARCH =====================
    public static SearchResult fibonacciSearch(int[] arr, int target) {
        long comparisons = 0;
        int n = arr.length;

        // Inisialisasi bilangan Fibonacci
        int fibMMm2 = 0; // (m-2)'th Fibonacci
        int fibMMm1 = 1; // (m-1)'th Fibonacci
        int fibM = fibMMm2 + fibMMm1; // m'th Fibonacci

        while (fibM < n) {
            fibMMm2 = fibMMm1;
            fibMMm1 = fibM;
            fibM = fibMMm2 + fibMMm1;
        }

        int offset = -1;

        while (fibM > 1) {
            int i = Math.min(offset + fibMMm2, n - 1);

            comparisons++;
            if (arr[i] < target) {
                fibM = fibMMm1;
                fibMMm1 = fibMMm2;
                fibMMm2 = fibM - fibMMm1;
                offset = i;
            } else {
                comparisons++;
                if (arr[i] > target) {
                    fibM = fibMMm2;
                    fibMMm1 = fibMMm1 - fibMMm2;
                    fibMMm2 = fibM - fibMMm1;
                } else {
                    return new SearchResult(i, comparisons); // Ditemukan
                }
            }
        }

        // Memeriksa elemen terakhir
        if (fibMMm1 == 1 && (offset + 1) < n) {
            comparisons++;
            if (arr[offset + 1] == target) {
                return new SearchResult(offset + 1, comparisons);
            }
        }

        return new SearchResult(-1, comparisons); // Tidak ditemukan
    }

    // ===================== INTERPOLATION SEARCH =====================
    public static SearchResult interpolationSearch(int[] arr, int target) {
        long comparisons = 0;
        int low = 0;
        int high = arr.length - 1;

        while (low <= high && target >= arr[low] && target <= arr[high]) {
            // Pengaman agar tidak terjadi division by zero jika ada duplikasi nilai
            if (arr[high] == arr[low]) {
                comparisons++;
                if (arr[low] == target) {
                    return new SearchResult(low, comparisons);
                } else {
                    return new SearchResult(-1, comparisons);
                }
            }

            // Menggunakan (long) pada pembilang untuk mencegah integer overflow
            int pos = low + (int) (((long) (target - arr[low]) * (high - low)) / (arr[high] - arr[low]));

            comparisons++;
            if (arr[pos] == target) {
                return new SearchResult(pos, comparisons); // Ditemukan
            }

            comparisons++;
            if (arr[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }

        return new SearchResult(-1, comparisons); // Tidak ditemukan
    }
}