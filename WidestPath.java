import java.util.*;

/**
 * Returns a widest path between two vertices in an undirected graph. A widest path between two
 * vertices maximizes the weight of the minimum-weight edge in the path.
 * <p/>
 * There are multiple ways to solve this problem. The following algorithm may be helpful:
 * - Kruskal's algorithm using Union Find
 * You are NOT allowed to use Prim's
 * Feel free to use any previous algorithms that you have already implemented.
 */
public final class WidestPath {
    private WidestPath() {}

    /**
     * Computes a widest path from {@param src} to {@param tgt} for an undirected graph.
     * If there are multiple widest paths, this method may return any one of them.
     * Input {@param g} guaranteed to be undirected.
     * Input {@param src} and {@param tgt} are guaranteed to be valid and in-bounds.
     * <p/>
     * Do NOT modify this method header.
     *
     * @param g   the graph
     * @param src the vertex from which to start the search
     * @param tgt the vertex to find via {@code src}
     * @return an ordered list of vertices on a widest path from {@code src} to {@code tgt}, or an
     * empty list if there is no such path. The first element is {@code src} and the last
     * element is {@code tgt}. If {@code src == tgt}, a list containing just that element is
     * returned.
     * @implSpec This method should run in worst-case O((n + m) log n) time.
     */
    public static List<Integer> getWidestPath(Graph g, int src, int tgt) {
        if (g.getSize() == 1 || src == tgt) {
            ArrayList<Integer> arr = new ArrayList<>();
            arr.add(src);
            return arr;
        }
        //Find maximum spanning tree using kruskals
        //use BFS to find the path between src and tgt. This will be the widest path
        ArrayList<Edge> edges = new ArrayList<>();
        for (int u = 0; u < g.getSize(); u++) {
            Set<Integer> neighbors = g.outNeighbors(u);
            for (int v : neighbors) {
                if (v != u && u < v) {
                    edges.add(new Edge(u, v, g.getWeight(u, v)));
                }
            }
        }

        Collections.sort(edges, Comparator.comparing(Edge::getEdgeWeight));
        Collections.reverse(edges);

        Graph tree = new Graph(g.getSize());
        UnionFind uf = new UnionFind(g.getSize());
        uf.makeSet();

        for (Edge e : edges) {
            int e1 = e.getEdge1();
            int e2 = e.getEdge2();

            if (uf.find(e1) != uf.find(e2)) {
                tree.addEdge(e1, e2, e.getEdgeWeight());
                tree.addEdge(e2, e1, e.getEdgeWeight());
                uf.union(e1, e2);
            }
        }

        return callBFS(tree, src, tgt);
    }

    static List<Integer> callBFS(Graph g, int src, int tgt) {
        boolean[] discovered = new boolean[g.getSize()];
        int[] parent = new int[g.getSize()];
        for (int i = 0; i < discovered.length; i++) {
            discovered[i] = false;
            parent[i] = -1;
        }

        ResizingDequeImpl<Integer> queue = new ResizingDequeImpl<>();
        List<Integer> widestPath = new ArrayList<>();

        queue.addFirst(src);
        discovered[src] = true;

        while (queue.size() != 0) {

            int v = queue.pollFirst();

            Set<Integer> adjacent = g.outNeighbors(v);
            for (int u : adjacent) {
                if (!discovered[u]) {
                    discovered[u] = true;
                    queue.addLast(u);
                    parent[u] = v;
                }
            }
        }

        while (tgt != parent[src]) {
            widestPath.add(tgt);
            tgt = parent[tgt];
        }

        if (widestPath.size() == 1) {
            return new ArrayList<Integer>();
        }

        Collections.reverse(widestPath);

        return widestPath;
    }
}
