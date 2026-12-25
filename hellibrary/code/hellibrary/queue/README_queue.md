# queue

Antrean dengan prinsip **FIFO**: data yang pertama masuk keluar pertama. Di dalamnya memakai `Linklist`.

| Method | Fungsi |
|---|---|
| `enqueue(data)` | Menambah di belakang antrean |
| `dequeue()` | Mengambil data terdepan, `null` jika kosong |
| `peek()` | Melihat data terdepan tanpa menghapus |
| `display()` | Mencetak isi antrean dari depan |
| `size()`, `isEmpty()` | Jumlah data dan cek kosong |

`enqueue`, `dequeue`, dan `peek` berjalan dalam waktu O(1).

```java
Queue queue = new Queue();
queue.enqueue("Andi");
queue.enqueue("Budi");
queue.dequeue(); // mengambil Andi
```
