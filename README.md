# TUGAS BESAR ALGORITMA DAN PEMROGRAMAN

**Kelompok 17 – Studi Kasus Reservasi Hotel**

## Deskripsi Proyek

Proyek ini merupakan Tugas Besar mata kuliah Algoritma dan Pemrograman dengan studi kasus Reservasi Hotel. Proyek ini dibuat untuk mengimplementasikan dan membandingkan kinerja algoritma sorting dan searching menggunakan bahasa pemrograman Java.

Pengujian dilakukan berdasarkan waktu eksekusi dan jumlah operasi perbandingan untuk mengetahui efisiensi masing-masing algoritma.

## Algoritma yang Digunakan

### Sorting
1. **Quick Sort** – Mengurutkan data menggunakan pendekatan divide and conquer.
2. **Selection Sort** – Mengurutkan data dengan memilih elemen terkecil secara berulang.

### Searching
1. **Fibonacci Search** – Mencari data menggunakan pembagian berdasarkan bilangan Fibonacci.
2. **Interpolation Search** – Memperkirakan posisi data berdasarkan nilai yang dicari.

## Skenario Pengujian

Pengujian dilakukan dengan ketentuan berikut:

- **Jumlah data:** 100, 1.000, 5.000, dan 10.000.
- **Kondisi data sorting:** Random, Ascending, dan Descending.
- **Posisi pencarian:** Awal, Tengah, Akhir, dan Not Found.
- **Jumlah percobaan:** 5 kali untuk setiap pengujian.
- **Parameter pengukuran:** Rata-rata waktu eksekusi dan jumlah operasi perbandingan.

## Struktur Repository

```text
TugasBesar_Alpro_Kelompok17/
│
├── src/
│   ├── DataGenerator.java
│   ├── MainEksperimen.java
│   ├── SearchingAlgorithms.java
│   └── SortingAlgorithms.java
│
├── laporan/
│   └── Laporan_Tugas_Besar_ALPRO.pdf
│
└── README.md
```

## Keterangan File Program

| File | Keterangan |
|---|---|
| `DataGenerator.java` | Menghasilkan data yang digunakan dalam pengujian. |
| `MainEksperimen.java` | Program utama untuk menjalankan seluruh eksperimen algoritma. |
| `SearchingAlgorithms.java` | Berisi implementasi Fibonacci Search dan Interpolation Search. |
| `SortingAlgorithms.java` | Berisi implementasi Quick Sort dan Selection Sort. |

## Cara Menjalankan Program

1. Clone atau download repository ini.
2. Buka project menggunakan IntelliJ IDEA.
3. Pastikan Java Development Kit (JDK) sudah terpasang.
4. Buka folder `src`.
5. Jalankan file `MainEksperimen.java`.
6. Hasil pengujian akan ditampilkan melalui Console.

## Anggota Kelompok

| No. | Nama | NIM |
|---|---|---|
| 1 | Alifatus Bilbina | 202510370110067 |
| 2 | Intan Retno Anjani | 202510370110176 |
| 3 | Muhammad Nabil Rizki Pratama | 202510370110094 |

## Teknologi yang Digunakan

- Bahasa Pemrograman: Java
- IDE: IntelliJ IDEA
- Version Control: Git
- Repository Hosting: GitHub

---

**Mata Kuliah:** Algoritma dan Pemrograman  
**Kelompok:** 17  
**Studi Kasus:** Reservasi Hotel
