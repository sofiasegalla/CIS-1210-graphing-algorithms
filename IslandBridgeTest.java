import org.junit.Before;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class IslandBridgeTest {

    public IslandBridgeTest() {
    }

    Graph smallConnected;
    Graph smallFalse;
    Graph smallNotConnected;

    @Before
    public void setupTestGraphs() {
        smallConnected = new Graph(2);
        smallConnected.addEdge(1, 0, 0);
        smallConnected.addEdge(0, 1, 0);

        smallFalse = new Graph(2);
        smallFalse.addEdge(1, 0, 0);

        smallNotConnected = new Graph(5);
        smallNotConnected.addEdge(1, 0, 0);
        smallNotConnected.addEdge(0, 2, 0);
        smallNotConnected.addEdge(2, 1, 0);
        smallNotConnected.addEdge(3, 4, 0);
    }

    @Test
    public void testSmallConnectedGraph() {
        assertTrue(IslandBridge.allNavigable(smallConnected, 0));
    }

    @Test
    public void testSmallFalseGraph() {
        assertTrue(IslandBridge.allNavigable(smallFalse, 0));
        assertFalse(IslandBridge.allNavigable(smallFalse, 1));
    }

    @Test
    public void testSmallNotConnectedGraph() {
        assertTrue(IslandBridge.allNavigable(smallNotConnected, 0));
        assertTrue(IslandBridge.allNavigable(smallNotConnected, 1));
        assertTrue(IslandBridge.allNavigable(smallNotConnected, 2));
        //should this be false?
        assertFalse(IslandBridge.allNavigable(smallNotConnected, 3));
    }

    @Test
    public void testLargeAlmostConnectedGraph() {
        Graph g = new Graph(20);
        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 19; j++) {
                if (i != j) {
                    g.addEdge(i, j, 0);
                }
            }
        }

        assertTrue(IslandBridge.allNavigable(g, 0));

        //isolated node:
        assertTrue(IslandBridge.allNavigable(g, 19));
    }

    @Test
    public void testNoEdges() {
        //all isolated nodes
        Graph g = new Graph(20);
        for (int i = 0; i < 20; i++) {
            assertTrue(IslandBridge.allNavigable(g, i));
        }
    }
}