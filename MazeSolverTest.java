import org.junit.Before;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class MazeSolverTest {

    public MazeSolverTest() {
    }

    private int[][] smallWriteupMaze;
    private int[][] noSolutionsMaze;

    @Before
    public void setupTestMazes() {
        smallWriteupMaze = new int[][]{
                {0, 0, 0, 0},
                {1, 1, 0, 0},
                {0, 0, 0, 1},
                {0, 0, 1, 0}
        };

        noSolutionsMaze = new int[][]{
                {1, 1, 1, 0, 0},
                {1, 0, 1, 0, 0},
                {1, 1, 1, 0, 0},
                {0, 0, 0, 0, 0}
        };
    }

    //when goal coordinate = source coordinate do we return both in our shortest path?
    //where should we be throwing exceptions?

    @Test
    public void noPathReturnsEmptyString() {
        List<Coordinate> noSol = new ArrayList<>();
        assertArrayEquals(noSol.toArray(), MazeSolver.getShortestPath(noSolutionsMaze,
                new Coordinate(1, 1), new Coordinate(3, 3)).toArray());
    }

    @Test
    public void testSmallWriteUpMaze() {
        List<Coordinate> actual = new ArrayList<>();
        actual = MazeSolver.getShortestPath(smallWriteupMaze,
                new Coordinate(0, 0), new Coordinate(3, 0));

        Coordinate[] expected = new Coordinate[4];
        expected[0] = new Coordinate(0, 0);
        expected[1] = new Coordinate(1, 0);
        expected[2] = new Coordinate(2, 0);
        expected[3] = new Coordinate(3, 0);

        assertArrayEquals(expected, actual.toArray());
    }

    @Test
    public void testSingletonMaze() {
        List<Coordinate> actual = new ArrayList<>();
        List<Coordinate> expected = new ArrayList<>();
        expected.add(new Coordinate(0, 0));
        int[][] maze = {{0, 0}, {0, 0}};
        actual = MazeSolver.getShortestPath(maze, new Coordinate(0, 0),
                new Coordinate(0, 0));
        assertArrayEquals(expected.toArray(), actual.toArray());
    }
}
