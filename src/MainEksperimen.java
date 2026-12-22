public class MainEksperimen {

    private static final int REPETITIONS = 5;
    private static final int[] SIZES = {100, 1000, 5000, 10000};

    public static void main(String[] args) {
        int[] masterData = DataGenerator.generateDataHotel(10000);

        // 1. DEMO SINGKAT (Menunjukkan kebenaran sorting & searching)
        System.out.println("=== DEMO SINGKAT (20 DATA PERTAMA DARI 100 DATA) ===");
        int[] demoArr = DataGenerator.sliceData(masterData, 100);
        System.out.print("Sebelum Sorting : ");
        DataGenerator.printSample(demoArr, 20);

        int[] demoQuick = demoArr.clone();
        SortingAlgorithms.quickSort(demoQuick);
        System.out.print("Sesudah Quick   : ");
        DataGenerator.printSample(demoQuick, 20);

        int[] demoSel = demoArr.clone();
        SortingAlgorithms.selectionSort(demoSel);
        System.out.print("Sesudah Select  : ");
        DataGenerator.printSample(demoSel, 20);

        int contohTarget = demoQuick[50];
        SearchingAlgorithms.SearchResult resFib = SearchingAlgorithms.fibonacciSearch(demoQuick, contohTarget);
        SearchingAlgorithms.SearchResult resInt = SearchingAlgorithms.interpolationSearch(demoQuick, contohTarget);
        System.out.println("\nContoh Searching Target: " + contohTarget);
        System.out.println("Fibonacci Search     -> Indeks: " + resFib.index + ", Perbandingan: " + resFib.comparisons);
        System.out.println("Interpolation Search -> Indeks: " + resInt.index + ", Perbandingan: " + resInt.comparisons);

        // 2. EKSPERIMEN SORTING
        System.out.println("\n\n=== TABEL HASIL EKSPERIMEN SORTING (RATA-RATA 5x ULANG) ===");
        System.out.printf("%-18s %-10s %-12s %-20s %-15s%n",
                "Algoritma", "Ukuran", "Kondisi", "Rata-rata waktu (ns)", "Perbandingan");
        System.out.println("-------------------------------------------------------------------------------");

        for (int size : SIZES) {
            int[] randomData = DataGenerator.sliceData(masterData, size);

            // Buat versi ascending
            int[] ascendingData = randomData.clone();
            SortingAlgorithms.quickSort(ascendingData);

            // Buat versi descending
            int[] descendingData = DataGenerator.reverseArray(ascendingData);

            String[] kondisiNames = {"Random", "Ascending", "Descending"};
            int[][] datasets = {randomData, ascendingData, descendingData};

            for (int k = 0; k < kondisiNames.length; k++) {
                runSortTest("Quick Sort", size, kondisiNames[k], datasets[k]);
                runSortTest("Selection Sort", size, kondisiNames[k], datasets[k]);
            }
        }

        // 3. EKSPERIMEN SEARCHING
        System.out.println("\n\n=== TABEL HASIL EKSPERIMEN SEARCHING (RATA-RATA 5x ULANG) ===");
        System.out.printf("%-22s %-10s %-16s %-20s %-15s %-10s%n",
                "Algoritma", "Ukuran", "Posisi target", "Rata-rata waktu (ns)", "Perbandingan", "Indeks");
        System.out.println("------------------------------------------------------------------------------------------------");

        for (int size : SIZES) {
            int[] sortedData = DataGenerator.sliceData(masterData, size);
            SortingAlgorithms.quickSort(sortedData); // Prasyarat: data terurut ascending

            // Menentukan target secara eksplisit (identik untuk kedua algoritma)
            String[] targetLabels = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};
            int[] targets = {
                    sortedData[0],                  // Awal
                    sortedData[size / 2],           // Tengah
                    sortedData[size - 1],           // Akhir
                    100                             // Tidak ditemukan (di bawah rentang 200.000)
            };

            for (int t = 0; t < targetLabels.length; t++) {
                runSearchTest("Fibonacci Search", size, targetLabels[t], sortedData, targets[t]);
                runSearchTest("Interpolation Search", size, targetLabels[t], sortedData, targets[t]);
            }
        }
    }

    private static void runSortTest(String namaAlgo, int size, String kondisi, int[] originalData) {
        long totalTime = 0;
        long totalComparisons = 0;

        for (int r = 0; r < REPETITIONS; r++) {
            int[] copy = originalData.clone(); // Kembalikan ke kondisi awal
            long startTime = System.nanoTime();
            SortingAlgorithms.SortResult result;

            if (namaAlgo.equals("Quick Sort")) {
                result = SortingAlgorithms.quickSort(copy);
            } else {
                result = SortingAlgorithms.selectionSort(copy);
            }

            long endTime = System.nanoTime();
            totalTime += (endTime - startTime);
            totalComparisons += result.comparisons;
        }

        long avgTime = totalTime / REPETITIONS;
        long avgComp = totalComparisons / REPETITIONS;

        System.out.printf("%-18s %-10d %-12s %-20d %-15d%n",
                namaAlgo, size, kondisi, avgTime, avgComp);
    }

    private static void runSearchTest(String namaAlgo, int size, String posisi, int[] sortedData, int target) {
        long totalTime = 0;
        long totalComparisons = 0;
        int lastIndex = -1;

        for (int r = 0; r < REPETITIONS; r++) {
            long startTime = System.nanoTime();
            SearchingAlgorithms.SearchResult result;

            if (namaAlgo.equals("Fibonacci Search")) {
                result = SearchingAlgorithms.fibonacciSearch(sortedData, target);
            } else {
                result = SearchingAlgorithms.interpolationSearch(sortedData, target);
            }

            long endTime = System.nanoTime();
            totalTime += (endTime - startTime);
            totalComparisons += result.comparisons;
            lastIndex = result.index;
        }

        long avgTime = totalTime / REPETITIONS;
        long avgComp = totalComparisons / REPETITIONS;

        System.out.printf("%-22s %-10d %-16s %-20d %-15d %-10d%n",
                namaAlgo, size, posisi, avgTime, avgComp, lastIndex);
    }
}