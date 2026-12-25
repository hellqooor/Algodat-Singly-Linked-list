import hellibrary.graph.Graph;

public class MainGraph {
    public static void main(String[] args) {
        System.out.println("=== GRAPH TIDAK BERARAH ===");
        Graph graph = new Graph();
        graph.addEdge("A", "B", 4);
        graph.addEdge("A", "C", 1);
        graph.addEdge("C", "B", 2);
        graph.addEdge("B", "D", 5);
        graph.addVertex("E");
        graph.display();
        System.out.println("BFS dari A      : " + graph.bfs("A"));
        System.out.println("DFS dari A      : " + graph.dfs("A"));
        System.out.println("Terpendek A ke D: " + graph.shortestPath("A", "D"));
        System.out.println("Terpendek A ke E: " + graph.shortestPath("A", "E"));

        graph.removeEdge("C", "B");
        System.out.println("Tanpa edge C-B  : " + graph.shortestPath("A", "D"));
        graph.removeVertex("B");
        System.out.println("Setelah B dihapus:");
        graph.display();

        System.out.println("\n=== GRAPH BERARAH ===");
        Graph berarah = new Graph(true);
        berarah.addEdge(1, 2);
        berarah.addEdge(2, 3);
        System.out.println("Ada 1 ke 2? " + berarah.hasEdge(1, 2));
        System.out.println("Ada 2 ke 1? " + berarah.hasEdge(2, 1));
    }
}
