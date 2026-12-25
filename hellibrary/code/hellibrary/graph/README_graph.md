# graph

`Graph` menyimpan titik (vertex) dan hubungan antar titik (edge) dalam bentuk adjacency list. Tiap baris adalah `Linklist`: node pertama berisi vertex, node berikutnya berisi tujuan dan bobot.

`new Graph()` membuat graph tidak berarah, `new Graph(true)` berarah.

| Method | Fungsi |
|---|---|
| `addVertex(v)` | Menambah titik |
| `addEdge(a, b)` | Menghubungkan dengan bobot 1 |
| `addEdge(a, b, bobot)` | Menghubungkan dengan bobot (tidak boleh negatif) |
| `removeVertex(v)` | Menghapus titik beserta hubungannya |
| `removeEdge(a, b)` | Menghapus hubungan |
| `hasEdge(a, b)` | Cek hubungan |
| `bfs(start)` | Penelusuran melebar |
| `dfs(start)` | Penelusuran mendalam |
| `shortestPath(a, b)` | Jalur terpendek (Dijkstra), kosong jika tidak ada |
| `display()` | Mencetak adjacency list |

Pencarian vertex dilakukan satu per satu, jadi cocok untuk graph kecil sampai sedang. `dfs` bersifat rekursif sehingga graph yang sangat panjang bisa menyebabkan `StackOverflowError`.

```java
Graph graph = new Graph();
graph.addEdge("A", "B", 4);
graph.addEdge("A", "C", 1);
graph.addEdge("C", "B", 2);
System.out.println(graph.shortestPath("A", "B")); // [A, C, B]
```
