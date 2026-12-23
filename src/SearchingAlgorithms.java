
public class SearchingAlgorithms {

    // Class pembantu untuk menyimpan indeks dan jumlah perbandingan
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
        int fibMMm2 = 0;
        int fibMMm1 = 1;
        int fibM = fibMMm2 + fibMMm1;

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
                    return new SearchResult(i, comparisons);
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

        return new SearchResult(-1, comparisons);
    }

    // ===================== INTERPOLATION SEARCH =====================
    public static SearchResult interpolationSearch(int[] arr, int target) {
        long comparisons = 0;
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            // Memeriksa target terhadap batas bawah
            comparisons++;
            if (target < arr[low]) {
                break;
            }

            // Memeriksa target terhadap batas atas
            comparisons++;
            if (target > arr[high]) {
                break;
            }

            // Pengaman jika semua elemen dalam rentang bernilai sama
            if (arr[high] == arr[low]) {
                if (arr[low] == target) {
                    comparisons++;
                    return new SearchResult(low, comparisons);
                } else {
                    comparisons++;
                    return new SearchResult(-1, comparisons);
                }
            }

            // Menghitung posisi perkiraan target
            // Menggunakan long untuk mencegah integer overflow
            int pos = low + (int) (
                    ((long) target - arr[low]) * (high - low)
                            / ((long) arr[high] - arr[low])
            );

            // Memeriksa apakah target ditemukan
            comparisons++;
            if (arr[pos] == target) {
                return new SearchResult(pos, comparisons);
            }

            // Menentukan arah pencarian
            comparisons++;
            if (arr[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }

        return new SearchResult(-1, comparisons);
    }
}
