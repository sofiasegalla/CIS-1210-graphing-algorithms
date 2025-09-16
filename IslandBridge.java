
import java.util.Set;

final public class IslandBridge {
    private IslandBridge() {
    }

    /**
     * See question details in the write-up. Input is guaranteed to be valid.
     *
     * @param g the input graph representing the islands as vertices and bridges as directed edges
     * @param x the starting node
     * @return true, if no matter how you navigate through the one-way bridges from node x,
     * there is always a way to drive back to node x, and false otherwise.
     * @implSpec This method should run in worst-case O(n + m) time.
     */
    public static boolean allNavigable(Graph g, int x) {
        //do BFS, get first connected component that contains x
        boolean[] discovered = new boolean[g.getSize()];
        ResizingDequeImpl<Integer> queue = new ResizingDequeImpl<>();

        queue.addFirst(x);
        discovered[x] = true;

        Set<Integer> adjacent = g.outNeighbors(x);

        //check if the node is isolated.
        if (adjacent.size() == 0) {
            return true;
        }

        while (queue.size() != 0) {
            x = queue.pollFirst();
            adjacent = g.outNeighbors(x);
            if (adjacent.size() == 0) {
                return false;
            }

            for (int u : adjacent) {
                if (!discovered[u]) {
                    discovered[u] = true;
                    queue.addLast(u);
                }
            }
        }
        if (!checkInEdges(g, x)) {
            return false;
        }
        return true;
    }

    static boolean checkInEdges(Graph g, int x) {
        for (int i = 0; i < g.getSize(); i++) {
            Set<Integer> adj = g.outNeighbors(i);
            for (int a : adj) {
                if (a == x) {
                    return true;
                }
            }
        }
        return false;
    }
}
