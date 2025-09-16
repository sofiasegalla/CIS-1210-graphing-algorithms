import java.util.*;

final public class MazeSolver {

    private MazeSolver() {
    }

    /**
     * Returns a list of coordinates on the shortest path from {@code src} to {@code tgt}
     * by executing a breadth-first search on the graph represented by a 2D-array of size m x n.
     * Please note, you MUST use your ResizingDeque implementation as the BFS queue for this method.
     * <p>
     * Input {@code maze} guaranteed to be a non-empty and valid matrix.
     * Input {@code src} and {@code tgt} are guaranteed to be valid, in-bounds, and not blocked.
     * <p>
     * Do NOT modify this method header.
     *
     * @param maze the input maze, which is a 2D-array of size m x n
     * @param src The starting Coordinate of the path on the matrix
     * @param tgt The target Coordinate of the path on the matrix
     * @return an empty list if there is no path from {@param src} to {@param tgt}, otherwise an
     * ordered list of vertices in the shortest path from {@param src} to {@param tgt},
     * with the first element being {@param src} and the last element being {@param tgt}.
     * @implSpec This method should run in worst-case O(m x n) time.
     */
    public static List<Coordinate> getShortestPath(int[][] maze, Coordinate src, Coordinate tgt) {
        int numCol = maze.length;
        int numRow = maze[0].length;

        if (numRow * numCol == 1 || src.equals(tgt)) {
            ArrayList<Coordinate> list = new ArrayList<>();
            list.add(src);
            return list;
        }

        boolean[] discovered = new boolean[numCol * numRow];
        int[] parent = new int[numCol * numRow];
        for (int i = 0; i < discovered.length; i++) {
            discovered[i] = false;
            parent[i] = -1;
        }

        //build the graph
        Graph g = new Graph(numCol * numRow);
        g = buildGraph(maze, g);

        //make the queue and list to store shortest path
        ResizingDequeImpl<Integer> queue = new ResizingDequeImpl<>();
        List<Coordinate> shortestPath = new ArrayList<>();

        //get source index, add to queue and discovered
        int v = getIndex(src, numRow);
        queue.addFirst(v);
        discovered[v] = true;

        while (queue.size() != 0) {

            v = queue.pollFirst();

            Set<Integer> adjacent = g.outNeighbors(v);
            for (int u : adjacent) {
                if (!discovered[u]) {
                    discovered[u] = true;
                    queue.addLast(u);
                    parent[u] = v;
                }
            }
        }

        int curr = getIndex(tgt, numRow);
        while (parent[curr] > -1) {
            shortestPath.add(getCoord(curr, numRow, numCol));
            curr = parent[curr];
        }

        if (shortestPath.size() >= 1) {
            shortestPath.add(src);
        }

        Collections.reverse(shortestPath);

        return shortestPath;
    }

    static int getIndex(Coordinate coord, int len) {
        return (coord.getY() * len) + coord.getX();
    }

    static Coordinate getCoord(int index, int numRow, int numCol) {
        int x = index % numRow;
        int y = index / numRow;
        return new Coordinate(x, y);
    }

    static Graph buildGraph(int[][] maze, Graph g) {

        int len = maze[0].length;
        int numCol = maze.length;
        int index = 0;
        for (int row = 0; row < maze.length; row++) {
            for (int col = 0; col < maze[0].length; col++) {
                //left: if col is less than 0
                if (col - 1 >= 0 && maze[row][col - 1] != 1) {
                    g.addEdge(index, index - 1, 0);
                }
                //right: if colum is greater than length
                if (col + 1 < len && maze[row][col + 1] != 1) {
                    g.addEdge(index, index + 1, 0);
                }
                //top: if row is less than 0
                if (row - 1 >= 0 && maze[row - 1][col] != 1) {
                    g.addEdge(index, index - len, 0);
                }
                //bottom: if row is greater than length
                if (row + 1 < numCol && maze[row + 1][col] != 1) {
                    g.addEdge(index, index + len, 0);
                }
                index++;
            }
        }
        return g;
    }
}
