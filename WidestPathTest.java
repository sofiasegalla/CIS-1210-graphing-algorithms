
import org.junit.Test;
import static org.junit.Assert.*;

public class WidestPathTest {

    public WidestPathTest() {
    }

    @Test
    public void testWidestPathNoSol() {
        Graph g = new Graph(2);
        Integer[] actual = {};
        assertArrayEquals(actual, WidestPath.getWidestPath(g, 0, 1).toArray());
    }

    @Test
    public void testWidestPathSmallGraph() {
        Graph g = new Graph(3);
        g.addEdge(0, 1, 10);
        g.addEdge(0, 2, 5);
        g.addEdge(1, 2, 4);
        Integer[] actual = {0, 2};

        assertArrayEquals(actual, WidestPath.getWidestPath(g, 0, 2).toArray());

        Integer[] actual2 = {0, 1};
        assertArrayEquals(actual2, WidestPath.getWidestPath(g, 0, 1).toArray());
    }

    @Test
    public void testWidestPathGraphTwo() {
        Graph g = new Graph(3);
        g.addEdge(0, 1, 5);
        g.addEdge(0, 2, 6);
        g.addEdge(1, 2, 10);

        Integer[] actual = {0, 2, 1};
        assertArrayEquals(WidestPath.getWidestPath(g, 0, 1).toArray(), actual);
    }

    @Test
    public void testSingletonGraph() {
        Graph g = new Graph(1);
        assertArrayEquals(WidestPath.getWidestPath(g, 0, 0).toArray(), new Integer[]{0});
    }
}