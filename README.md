# hellibrary

Library Java berisi struktur data dan algoritma sorting, dibuat untuk dipakai ulang di proyek lain. Bisa dikompilasi untuk Java 8 ke atas.

## Struktur

| Folder (package) | Class | Fungsi |
|---|---|---|
| `linkedlist` | `Node`, `DoubleNode`, `Linklist`, `DoublyLinkedlist`, `CircularLinkList` | Dasar penyimpanan data |
| `stack` | `Stack` | Tumpukan, LIFO (masuk terakhir, keluar pertama) |
| `queue` | `Queue` | Antrean, FIFO (masuk pertama, keluar pertama) |
| `sorting` | `BubbleSort`, `InsertionSort`, `SelectionSort`, `ShellSort`, `MergeSort`, `QuickSort` | Mengurutkan array dan linked list |
| `tree` | `BinaryTree` | Binary search tree |
| `graph` | `Graph` | Graph, penelusuran, dan jalur terpendek |

## Hubungan antar bagian

- `Node` dipakai oleh `Linklist` dan `CircularLinkList`.
- `DoubleNode` dipakai oleh `DoublyLinkedlist` dan `BinaryTree`.
- `Linklist` dipakai oleh `Stack`, `Queue`, dan `Graph`.
- Sorting bekerja pada `Linklist` atau array `int`, `float`, `double`.

## Membuat JAR

Jalankan di folder utama library:

    javac --release 8 -d out src/hellibrary/*/*.java
    jar cf hellibrary.jar -C out .

## Memakai library

    import hellibrary.stack.Stack;

Kompilasi dan jalankan dengan `-cp hellibrary.jar`. Jika memakai `import java.util.*;`, import `Stack` dan `Queue` milik hellibrary secara eksplisit agar tidak tertukar.
