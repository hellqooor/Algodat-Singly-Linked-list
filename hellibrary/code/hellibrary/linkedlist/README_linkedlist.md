# linkedlist

Linked list adalah deretan node yang saling terhubung. Ukurannya bertambah sesuai data.

## Node
- `Node`: menyimpan data (`stuff`) dan penunjuk ke node berikutnya (`nextNode`).
- `DoubleNode`: sama, ditambah penunjuk ke node sebelumnya (`prevNode`).

## Linklist (satu arah)

| Method | Fungsi |
|---|---|
| `autoinsert(data)` | Menambah di depan |
| `addLast(data)` | Menambah di belakang |
| `specinsert(data, index)` | Menyisipkan di index tertentu (0 sampai `size`) |
| `removeFirst()` | Mengambil dan menghapus data terdepan, `null` jika kosong |
| `delete(data)` | Menghapus data pertama yang cocok, hasil `true`/`false` |
| `search(data)` | Hasil index data, atau `-1` |
| `traversal()` | Mencetak isi list |
| `toString()` | Isi list dalam bentuk `[a, b, c]` |
| `size()`, `isEmpty()` | Jumlah data dan cek kosong |
| `getHead()`, `setHead(node)` | Akses node pertama, dipakai sorting dan graph |

## DoublyLinkedlist (dua arah)
Method: `autoinsert`, `addLast`, `delete`, `traversal`, `size`, `isEmpty`. Penghapusan menyambung kembali node sebelum dan sesudahnya.

## CircularLinkList (melingkar)
Method sama dengan doubly. Node terakhir menunjuk kembali ke node pertama.

## Contoh

```java
Linklist list = new Linklist();
list.addLast("A");
list.addLast("C");
list.specinsert("B", 1);
System.out.println(list); // [A, B, C]
```
