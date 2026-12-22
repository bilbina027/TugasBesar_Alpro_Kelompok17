import java.util.Random;

public class DataGenerator {

    // Menghasilkan 10.000 data Reservasi Hotel (200.000 - 5.000.000)
    public static int[] generateDataHotel(int jumlahData) {
        Random rand = new Random(42); // Seed tetap agar hasil bisa direproduksi
        int[] data = new int[jumlahData];
        int nilaiMinimum = 200000;
        int nilaiMaksimum = 5000000;

        for (int i = 0; i < jumlahData; i++) {
            data[i] = nilaiMinimum + rand.nextInt(nilaiMaksimum - nilaiMinimum + 1);
        }
        return data;
    }

    // Mengambil awalan array sesuai ukuran pengujian (100, 1000, 5000, 10000)
    public static int[] sliceData(int[] source, int size) {
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = source[i];
        }
        return result;
    }

    // Membalik array ascending menjadi descending
    public static int[] reverseArray(int[] ascendingArr) {
        int n = ascendingArr.length;
        int[] desc = new int[n];
        for (int i = 0; i < n; i++) {
            desc[i] = ascendingArr[n - 1 - i];
        }
        return desc;
    }

    // Menampilkan sebagian data (untuk keperluan demo/pengecekan)
    public static void printSample(int[] data, int count) {
        int limit = Math.min(count, data.length);
        for (int i = 0; i < limit; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }

    // Main method opsional jika ingin menjalankan DataGenerator secara terpisah saat demo
    public static void main(String[] args) {
        int jumlahData = 10000;
        int[] data = generateDataHotel(jumlahData);

        System.out.println("STUDI KASUS: Reservasi Hotel");
        System.out.println("Atribut: Total Harga (Rp)");
        System.out.println("Jumlah data: " + jumlahData);
        System.out.println("\n20 data pertama:");
        printSample(data, 20);

        int min = data[0];
        int max = data[0];
        for (int i = 1; i < jumlahData; i++) {
            if (data[i] < min) min = data[i];
            if (data[i] > max) max = data[i];
        }
        System.out.println("Nilai minimum: " + min);
        System.out.println("Nilai maksimum: " + max);
    }
}