# sorting

Semua class punya method statis `sort(...)` untuk `Linklist`, `int[]`, `float[]`, dan `double[]`. Hasilnya urut menaik dan data asli langsung diubah.

| Class | Cara kerja | Rata-rata | Terburuk | Stabil |
|---|---|---|---|---|
| `BubbleSort` | Menukar pasangan bersebelahan yang salah urut | O(n²) | O(n²) | Ya |
| `InsertionSort` | Menyisipkan tiap data ke bagian yang sudah urut | O(n²) | O(n²) | Ya |
| `SelectionSort` | Memilih nilai terkecil berulang kali | O(n²) | O(n²) | Tidak |
| `ShellSort` | Insertion sort dengan jarak yang makin kecil | Tergantung jarak | O(n²) | Tidak |
| `MergeSort` | Membelah dua, urutkan, lalu gabungkan | O(n log n) | O(n log n) | Ya |
| `QuickSort` | Membagi data berdasarkan pivot | O(n log n) | O(n²) | Tidak |

Stabil berarti data yang nilainya sama tetap pada urutan semula.

## Batasan
- Data dalam `Linklist` harus sejenis, `Comparable`, dan tidak `null`.
- `QuickSort` pada linked list memakai elemen terakhir sebagai pivot. Untuk data besar yang sudah urut atau banyak yang kembar, ia lambat dan bisa `StackOverflowError`. Gunakan `MergeSort` untuk kasus itu.

```java
int[] data = {3, 1, 2};
MergeSort.sort(data); // [1, 2, 3]
```
