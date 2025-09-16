import java.util.*;

/**
 * Provides access to Dijkstra's algorithm for a weighted graph.
 */
final public class Dijkstra {
    private Dijkstra() {}

    /**
     * Computes the shortest path between two nodes in a weighted graph.
     * Input graph is guaranteed to be valid and have no negative-weighted edges.
     *
     * @param g   the weighted graph to compute the shortest path on
     * @param src the source node
     * @param tgt the target node
     * @return an empty list if there is no path from {@param src} to {@param tgt}, otherwise an
     * ordered list of vertices in the shortest path from {@param src} to {@param tgt},
     * with the first element being {@param src} and the last element being {@param tgt}.
     */
    public static List<Integer> getShortestPath(Graph g, int src, int tgt) {
        if (src == tgt) {
            List<Integer> arr = new ArrayList<>();
            arr.add(src);
            return arr;
        }
        int[] dist = new int[g.getSize()];
        int[] parent = new int[g.getSize()];
        BinaryMinHeapImpl<Integer, Integer> queue = new BinaryMinHeapImpl<>();

        for (int i = 0; i < g.getSize(); i++) {
            dist[i] = Integer.MAX_VALUE;
            parent[i] = -1;
            queue.add(dist[i], i);
        }

        List<Integer> shortestPath = new ArrayList<>();


        dist[src] = 0;
        queue.decreaseKey(src, 0);

        while (!queue.isEmpty()) {
            int u = queue.extractMin().value;
            Set<Integer> adjacent = g.outNeighbors(u);

            for (int v : adjacent) {
                if (dist[v] > dist[u] + g.getWeight(u, v)) {
                    dist[v] = dist[u] + g.getWeight(u, v);
                    if (queue.containsValue(v)) {
                        queue.decreaseKey(v, dist[v]);
                    }
                    parent[v] = u;
                }
            }
        }

        int curr = tgt;

        while (curr != parent[src]) {
            shortestPath.add(curr);
            curr = parent[curr];
        }

        if (shortestPath.size() == 1) {
            return new ArrayList<Integer>();
        }

        Collections.reverse(shortestPath);
        return shortestPath;
    }
}