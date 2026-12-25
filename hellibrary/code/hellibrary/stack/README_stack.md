# stack

Tumpukan dengan prinsip **LIFO**: data yang terakhir masuk keluar pertama. Di dalamnya memakai `Linklist`, dengan bagian depan list sebagai puncak tumpukan.

| Method | Fungsi |
|---|---|
| `push(data)` | Menaruh data di puncak |
| `pop()` | Mengambil data puncak, `null` jika kosong |
| `peek()` | Melihat data puncak tanpa menghapus |
| `display()` | Mencetak isi dari puncak ke dasar |
| `size()`, `isEmpty()` | Jumlah data dan cek kosong |

`push`, `pop`, dan `peek` berjalan dalam waktu O(1).

```java
Stack stack = new Stack();
stack.push(1);
stack.push(2);
stack.pop(); // mengambil 2
```
