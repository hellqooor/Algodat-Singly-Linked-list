# tree

`BinaryTree` adalah **binary search tree**: nilai lebih kecil ada di kiri, nilai lebih besar di kanan. Node-nya memakai `DoubleNode` (`prevNode` = anak kiri, `nextNode` = anak kanan).

| Method | Fungsi |
|---|---|
| `insert(data)` | Menambah data, `false` jika sudah ada |
| `search(data)` | Cek apakah data ada |
| `delete(data)` | Menghapus data, `false` jika tidak ada |
| `inorder()` | Kiri, akar, kanan (hasilnya urut) |
| `preorder()` | Akar, kiri, kanan |
| `postorder()` | Kiri, kanan, akar |
| `height()` | Jumlah tingkat tree |
| `size()`, `isEmpty()` | Jumlah data dan cek kosong |

Data harus sejenis, `Comparable`, dan tidak `null`. Tree tidak menyeimbangkan diri, jadi jika data dimasukkan sudah urut, bentuknya memanjang dan operasi melambat menjadi O(n).

```java
BinaryTree tree = new BinaryTree();
tree.insert(50);
tree.insert(30);
tree.inorder(); // [30] [50]
```
