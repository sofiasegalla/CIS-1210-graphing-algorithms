
import org.junit.Test;
import static org.junit.Assert.*;

public class DijkstraTest {

    public DijkstraTest() {
    }

    @Test
    public void testGraphTwoPaths() {
        Graph g = new Graph(4);
        g.addEdge(0, 1, 4);
        g.addEdge(1, 2, 5);
        g.addEdge(0, 2, 10);

        Integer[] x = {0, 1, 2};
        assertArrayEquals(x, Dijkstra.getShortestPath(g, 0, 2).toArray());
    }

    @Test
    public void testNoSolutions() {
        Graph g = new Graph(2);

        Integer[] x = {};
        assertArrayEquals(x, Dijkstra.getShortestPath(g, 0, 1).toArray());
    }

    @Test
    public void testNoSolutionsTWO() {
        Graph g = new Graph(2);

        Integer[] x = {};
        assertArrayEquals(x, Dijkstra.getShortestPath(g, 0, -1).toArray());
    }

    @Test
    public void testBigGraph() {
        Graph g = new Graph(7);

        g.addEdge(0, 1, 10);
        g.addEdge(0, 4, 5);
        g.addEdge(1, 2, 9);
        g.addEdge(2, 5, 4);
        g.addEdge(5, 6, 2);
        g.addEdge(6, 0, 1);
        g.addEdge(5, 4, 3);
        g.addEdge(4, 3, 6);
        g.addEdge(3, 0, 7);

        Integer[] a = {0, 1};
        assertArrayEquals(a, Dijkstra.getShortestPath(g, 0, 1).toArray());

        Integer[] b = {1, 2, 5, 6, 0};
        assertArrayEquals(b, Dijkstra.getShortestPath(g, 1, 0).toArray());

        Integer[] c = {0, 1, 2};
        assertArrayEquals(c, Dijkstra.getShortestPath(g, 0, 2).toArray());

        Integer[] d = {6, 0, 4};
        assertArrayEquals(d, Dijkstra.getShortestPath(g, 6, 4).toArray());

        Integer[] e = {4, 3, 0};
        assertArrayEquals(e, Dijkstra.getShortestPath(g, 4, 0).toArray());
    }
}