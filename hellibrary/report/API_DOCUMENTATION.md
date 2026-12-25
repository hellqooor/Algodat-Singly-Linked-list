# Dokumentasi API hellibrary

API (Application Programming Interface) adalah daftar class dan method `public` yang dipakai program lain untuk menggunakan library ini. hellibrary adalah API library Java, bukan web API (tidak ada server atau endpoint HTTP).

## Cara mengaplikasikan

1. Letakkan `hellibrary.jar` di folder proyek.
2. Import class yang dibutuhkan.
3. Buat objek, lalu panggil method-nya.

```java
import hellibrary.stack.Stack;

public class Aplikasi {
    public static void main(String[] args) {
        Stack riwayat = new Stack();
        riwayat.push("Beranda");
        riwayat.push("Profil");
        riwayat.pop();                      // kembali
        System.out.println(riwayat.peek()); // Beranda
    }
}
```

Kompilasi: `javac -cp hellibrary.jar Aplikasi.java`

Jalankan: `java -cp "hellibrary.jar;." Aplikasi` (Windows) atau `java -cp hellibrary.jar:. Aplikasi` (Linux/macOS).

## hellibrary.linkedlist

### Node dan DoubleNode
| Anggota | Keterangan |
|---|---|
| `new Node(Object data)` | Field: `stuff`, `nextNode` |
| `new DoubleNode(Object data)` | Field: `stuff`, `nextNode`, `prevNode` |

### Linklist
| Method | Hasil |
|---|---|
| `void autoinsert(Object data)` | Tambah di depan |
| `void addLast(Object data)` | Tambah di belakang |
| `void specinsert(Object data, int index)` | Sisip di index; index salah hanya mencetak pesan |
| `Object removeFirst()` | Data terdepan, atau `null` |
| `boolean delete(Object data)` | `true` jika terhapus |
| `int search(Object data)` | Index, atau `-1` |
| `void traversal()` | Cetak isi |
| `String toString()` | Bentuk `[a, b, c]` |
| `int size()`, `boolean isEmpty()` | Jumlah data, cek kosong |
| `Node getHead()`, `void setHead(Node n)` | Untuk keperluan internal; hindari mengubah node langsung |

### DoublyLinkedlist dan CircularLinkList
`void autoinsert(Object)`, `void addLast(Object)`, `boolean delete(Object)`, `void traversal()`, `int size()`, `boolean isEmpty()`

## hellibrary.stack.Stack
| Method | Hasil |
|---|---|
| `void push(Object data)` | Taruh di puncak |
| `Object pop()` | Ambil puncak, atau `null` |
| `Object peek()` | Lihat puncak, atau `null` |
| `void display()` | Cetak isi |
| `int size()`, `boolean isEmpty()` | Jumlah data, cek kosong |

## hellibrary.queue.Queue
| Method | Hasil |
|---|---|
| `void enqueue(Object data)` | Tambah di belakang |
| `Object dequeue()` | Ambil terdepan, atau `null` |
| `Object peek()` | Lihat terdepan, atau `null` |
| `void display()` | Cetak isi |
| `int size()`, `boolean isEmpty()` | Jumlah data, cek kosong |

## hellibrary.sorting
Class: `BubbleSort`, `InsertionSort`, `SelectionSort`, `ShellSort`, `MergeSort`, `QuickSort`. Masing-masing punya:

- `static void sort(Linklist list)`
- `static void sort(int[] arr)`
- `static void sort(float[] arr)`
- `static void sort(double[] arr)`

```java
int[] nilai = {80, 65, 90};
QuickSort.sort(nilai); // [65, 80, 90]
```

## hellibrary.tree.BinaryTree
| Method | Hasil |
|---|---|
| `boolean insert(Comparable data)` | `false` jika sudah ada |
| `boolean search(Comparable data)` | `true` jika ada |
| `boolean delete(Comparable data)` | `true` jika terhapus |
| `void inorder()`, `preorder()`, `postorder()` | Cetak traversal |
| `int height()`, `int size()`, `boolean isEmpty()` | Tinggi, jumlah, cek kosong |

## hellibrary.graph.Graph
| Method | Hasil |
|---|---|
| `new Graph()`, `new Graph(boolean directed)` | Tidak berarah, atau sesuai parameter |
| `void addVertex(Object v)` | Tambah titik |
| `void addEdge(Object a, Object b)` | Bobot 1 |
| `void addEdge(Object a, Object b, int bobot)` | Berbobot |
| `void removeVertex(Object v)`, `void removeEdge(Object a, Object b)` | Hapus |
| `boolean hasEdge(Object a, Object b)` | Cek hubungan |
| `Linklist bfs(Object start)`, `Linklist dfs(Object start)` | Urutan kunjungan |
| `Linklist shortestPath(Object a, Object b)` | Jalur terpendek, atau list kosong |
| `void display()` | Cetak adjacency list |

## Penanganan kesalahan

| Situasi | Perilaku |
|---|---|
| Stack atau queue kosong | Mencetak pesan, hasil `null` |
| Bobot negatif atau vertex `null` pada `addVertex` | `IllegalArgumentException` |
| Data berbeda jenis pada tree atau sorting | `ClassCastException` |
