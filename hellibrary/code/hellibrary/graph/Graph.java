package hellibrary.graph;

import hellibrary.linkedlist.Linklist;
import hellibrary.linkedlist.Node;

public class Graph {
    private final Linklist rows = new Linklist();
    private final boolean directed;

    public Graph() {
        this(false);
    }

    public Graph(boolean directed) {
        this.directed = directed;
    }

    private Linklist row(Object v) {
        for (Node n = rows.getHead(); n != null; n = n.nextNode) {
            Linklist r = (Linklist) n.stuff;
            if (r.getHead().stuff.equals(v)) return r;
        }
        return null;
    }

    private int indexOf(Object v) {
        int i = 0;
        for (Node n = rows.getHead(); n != null; n = n.nextNode, i++) {
            if (((Linklist) n.stuff).getHead().stuff.equals(v)) return i;
        }
        return -1;
    }

    private static Node edge(Linklist r, Object to) {
        for (Node n = r.getHead().nextNode; n != null; n = n.nextNode) {
            if (((Object[]) n.stuff)[0].equals(to)) return n;
        }
        return null;
    }

    public void addVertex(Object v) {
        if (v == null) throw new IllegalArgumentException("Vertex tidak boleh null");
        if (row(v) == null) {
            Linklist r = new Linklist();
            r.addLast(v);
            rows.addLast(r);
        }
    }

    public void addEdge(Object from, Object to) {
        addEdge(from, to, 1);
    }

    public void addEdge(Object from, Object to, int weight) {
        if (weight < 0) throw new IllegalArgumentException("Weight must be >= 0");
        addVertex(from);
        addVertex(to);
        put(row(from), to, weight);
        if (!directed) put(row(to), from, weight);
    }

    private static void put(Linklist r, Object to, int weight) {
        Node e = edge(r, to);
        if (e == null) r.addLast(new Object[]{to, weight});
        else ((Object[]) e.stuff)[1] = weight;
    }

    private static void unlink(Linklist r, Object to) {
        Node prev = r.getHead();
        while (prev.nextNode != null) {
            if (((Object[]) prev.nextNode.stuff)[0].equals(to)) {
                prev.nextNode = prev.nextNode.nextNode;
                r.setHead(r.getHead()); // hitung ulang tail dan size
                return;
            }
            prev = prev.nextNode;
        }
    }

    public void removeEdge(Object from, Object to) {
        Linklist a = row(from);
        if (a != null) unlink(a, to);
        Linklist b = row(to);
        if (!directed && b != null) unlink(b, from);
    }

    public void removeVertex(Object v) {
        Linklist kept = new Linklist();
        for (Node n = rows.getHead(); n != null; n = n.nextNode) {
            Linklist r = (Linklist) n.stuff;
            if (!r.getHead().stuff.equals(v)) {
                unlink(r, v);
                kept.addLast(r);
            }
        }
        rows.setHead(kept.getHead());
    }

    public boolean hasEdge(Object from, Object to) {
        Linklist r = row(from);
        return r != null && edge(r, to) != null;
    }

    public Linklist bfs(Object start) {
        Linklist order = new Linklist();
        if (row(start) == null) return order;
        boolean[] visited = new boolean[rows.size()];
        Linklist queue = new Linklist();
        queue.addLast(start);
        visited[indexOf(start)] = true;
        while (!queue.isEmpty()) {
            Object v = queue.removeFirst();
            order.addLast(v);
            for (Node n = row(v).getHead().nextNode; n != null; n = n.nextNode) {
                Object to = ((Object[]) n.stuff)[0];
                int i = indexOf(to);
                if (!visited[i]) {
                    visited[i] = true;
                    queue.addLast(to);
                }
            }
        }
        return order;
    }

    public Linklist dfs(Object start) {
        Linklist order = new Linklist();
        if (row(start) == null) return order;
        dfs(start, new boolean[rows.size()], order);
        return order;
    }

    private void dfs(Object v, boolean[] visited, Linklist order) {
        visited[indexOf(v)] = true;
        order.addLast(v);
        for (Node n = row(v).getHead().nextNode; n != null; n = n.nextNode) {
            Object to = ((Object[]) n.stuff)[0];
            if (!visited[indexOf(to)]) dfs(to, visited, order);
        }
    }

    public Linklist shortestPath(Object start, Object end) {
        Linklist path = new Linklist();
        int s = indexOf(start), t = indexOf(end);
        if (s < 0 || t < 0) return path;

        int size = rows.size();
        Linklist[] r = new Linklist[size];
        int k = 0;
        for (Node n = rows.getHead(); n != null; n = n.nextNode) r[k++] = (Linklist) n.stuff;

        long[] dist = new long[size];
        int[] prev = new int[size];
        boolean[] done = new boolean[size];
        for (int i = 0; i < size; i++) {
            dist[i] = Long.MAX_VALUE;
            prev[i] = -1;
        }
        dist[s] = 0;

        while (true) {
            int v = -1;
            for (int i = 0; i < size; i++) {
                if (!done[i] && dist[i] != Long.MAX_VALUE && (v < 0 || dist[i] < dist[v])) v = i;
            }
            if (v < 0 || v == t) break;
            done[v] = true;
            for (Node n = r[v].getHead().nextNode; n != null; n = n.nextNode) {
                Object[] e = (Object[]) n.stuff;
                int to = indexOf(e[0]);
                long d = dist[v] + (Integer) e[1];
                if (d < dist[to]) {
                    dist[to] = d;
                    prev[to] = v;
                }
            }
        }

        if (dist[t] == Long.MAX_VALUE) return path;
        for (int v = t; v >= 0; v = prev[v]) path.autoinsert(r[v].getHead().stuff);
        return path;
    }

    public void display() {
        for (Node n = rows.getHead(); n != null; n = n.nextNode) {
            Linklist row = (Linklist) n.stuff;
            System.out.print(row.getHead().stuff + " ->");
            for (Node e = row.getHead().nextNode; e != null; e = e.nextNode) {
                Object[] data = (Object[]) e.stuff;
                System.out.print(" " + data[0] + "(" + data[1] + ")");
            }
            System.out.println();
        }
    }
}
