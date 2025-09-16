import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class GraphTest {

    public GraphTest() {
    }

    @Test
    public void testSimpleGraphInitialization() {
        Graph g = new Graph(2);
        g.addEdge(0, 1, 0);
        g.addEdge(1, 0, 0);

        assertEquals(2, g.getSize());
        assertTrue(g.hasEdge(0, 1));
        assertEquals(0, g.getWeight(0, 1));
    }

    @Test
    public void testLessSimpleGraphInitialization() {
        Graph g = new Graph(4);
        g.addEdge(0, 1, 0);
        g.addEdge(0, 2, 0);
        g.addEdge(0, 3, 0);
        g.addEdge(1, 0, 0);
        g.addEdge(1, 2, 0);
        g.addEdge(1, 3, 0);
        g.addEdge(2, 3, 0);

        assertEquals(4, g.getSize());
        assertTrue(g.hasEdge(0, 1));
        assertEquals(0, g.getWeight(0, 1));
    }

    @Test
    public void testBigConnectedGraphWooo() {
        Graph g = new Graph(10);

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (i != j) {
                    g.addEdge(i, j, 0);
                }
            }
        }
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (i != j) {
                    assertTrue(g.hasEdge(i, j));
                    assertEquals(0, g.getWeight(i, j));
                }
            }
        }
        assertEquals(10, g.getSize());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidNode() {
        Graph g = new Graph(-1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testHasEdgeInvalidVertexU() {
        Graph g = new Graph(4);
        g.hasEdge(5, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testHasEdgeInvalidVertexV() {
        Graph g = new Graph(4);
        g.hasEdge(0, 5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetWeightInvalidVertexU() {
        Graph g = new Graph(4);
        g.getWeight(5, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetWeightInvalidVertexV() {
        Graph g = new Graph(4);
        g.getWeight(0, 5);
    }

    @Test(expected = NoSuchElementException.class)
    public void testGetWeightNoEdge() {
        Graph g = new Graph(4);
        g.getWeight(0, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddEdgeInvalidVertexU() {
        Graph g = new Graph(4);
        g.addEdge(5, 0, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddEdgeInvalidVertexV() {
        Graph g = new Graph(4);
        g.addEdge(0, 5, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testOutNeighborsInvalidVertexV() {
        Graph g = new Graph(4);
        g.outNeighbors(5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddEdgeSameVertex() {
        Graph g = new Graph(4);
        g.addEdge(1, 1, 0);

    }

    @Test
    public void testOutNeighbors() {
        Graph g = new Graph(4);
        g.addEdge(0, 1, 10);
        g.addEdge(0, 2, 10);

        Set<Integer> out = g.outNeighbors(0);
        int x = 1;
        for (int i : out) {
            assertEquals(i, x);
            x++;
        }
    }



}
