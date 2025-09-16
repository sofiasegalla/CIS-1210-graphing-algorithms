import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class ResizingDequeImplTest {

    public ResizingDequeImplTest() {
    }

    @Test
    public void testAddSimple() {
        ResizingDequeImpl deque = new ResizingDequeImpl();
        deque.addFirst(1);
        deque.addLast(3);
        Object[] arr = deque.getArray();

        assertArrayEquals(new Object[] {1, 3}, arr);
    }

    @Test
    public void testAddSimpleResize() {
        ResizingDequeImpl deque = new ResizingDequeImpl();
        deque.addFirst(2);
        assertEquals(0, deque.getFirstInd());
        deque.addFirst(1);
        assertEquals(1, deque.getFirstInd());
        deque.addFirst(3);
        assertEquals(3, deque.getFirstInd());
        deque.addFirst(4);
        assertEquals(1, deque.getLastInd());
        Object[] actual = deque.getArray();
        assertArrayEquals(new Object[] {1, 2, 4, 3}, actual);

        deque.addLast(9);
        actual = deque.getArray();
        assertArrayEquals(new Object[] {4, 3, 1, 2, 9, null, null, null}, actual);
    }

    @Test
    public void sameAddSimpleResizeDifferentPointers() {
        ResizingDequeImpl deque = new ResizingDequeImpl();
        deque.addLast(1);
        deque.addLast(3);
        Object[] actual = deque.getArray();
        assertArrayEquals(new Object[] {1, 3}, actual);

        deque.addFirst(7);
        assertEquals(3, deque.getFirstInd());
        actual = deque.getArray();
        assertArrayEquals(new Object[] {1, 3, null, 7}, actual);
    }

    @Test
    public void testAddHomeWorkExamples1() {
        ResizingDequeImpl d = new ResizingDequeImpl();

        d.setDeque(new Object[] {1, 2, 4, 3});
        d.setFirstInd(0);
        d.setLastInd(3);
        d.setFilled(4);

        d.addLast(9);
        Object[] actual = d.getArray();
        assertArrayEquals(new Object[] {1, 2, 4, 3, 9, null, null, null}, actual);
    }

    @Test
    public void testAddHomeWorkExamples2() {
        ResizingDequeImpl d = new ResizingDequeImpl();

        d.setDeque(new Object[] {1, 2, 4, 3});
        d.setFirstInd(1);
        d.setLastInd(0);
        d.setFilled(4);

        d.addLast(9);
        Object[] actual = d.getArray();
        assertArrayEquals(new Object[] {2, 4, 3, 1, 9, null, null, null}, actual);
    }

    @Test
    public void testAddHomeWorkExamples3() {
        ResizingDequeImpl d = new ResizingDequeImpl();

        d.setDeque(new Object[] {null, null, null, null, 1, 2, 4, 3});
        d.setFirstInd(4);
        d.setLastInd(7);
        d.setFilled(4);

        d.addLast(5);
        Object[] actual = d.getArray();
        assertArrayEquals(new Object[] {5, null, null, null, 1, 2, 4, 3}, actual);

        d.addFirst(9);
        actual = d.getArray();
        assertArrayEquals(new Object[] {5, null, null, 9, 1, 2, 4, 3}, actual);
    }

    @Test
    public void testPollSimple() {
        ResizingDequeImpl deque = new ResizingDequeImpl();
        deque.addFirst(1);
        deque.addLast(3);

        deque.pollLast();
        Object[] arr = deque.getArray();

        assertArrayEquals(new Object[] {1, null}, arr);
        assertEquals(0, deque.getFirstInd());
        assertEquals(0, deque.getLastInd());
    }

    @Test
    public void testPollSimpleResize() {
        ResizingDequeImpl d = new ResizingDequeImpl();

        d.setDeque(new Object[] {null, 1, null, null});
        d.setFirstInd(1);
        d.setLastInd(1);
        d.setFilled(1);

        d.pollFirst();
        Object[] actual = d.getArray();
        assertArrayEquals(new Object[] {null, null}, actual);
    }

    @Test
    public void testPollHomeworkExample() {
        ResizingDequeImpl d = new ResizingDequeImpl();

        d.setDeque(new Object[] {null, null, null, null, 1, 2, null, null});
        d.setFirstInd(4);
        d.setLastInd(5);
        d.setFilled(2);

        d.pollLast();
        Object[] actual = d.getArray();
        assertArrayEquals(new Object[] {1, null, null, null}, actual);
    }

    @Test
    public void testAddNullCase() {
        ResizingDequeImpl d = new ResizingDequeImpl();
        d.addFirst(1);
        d.addFirst(null);

        assertNull(d.peekFirst());
        assertEquals(1, d.peekLast());
    }

    @Test(expected = NoSuchElementException.class)
    public void testPollFirstEmptyArray() {
        ResizingDequeImpl d = new ResizingDequeImpl();
        d.pollFirst();
    }

    @Test(expected = NoSuchElementException.class)
    public void testPollLastEmptyArray() {
        ResizingDequeImpl d = new ResizingDequeImpl();
        d.pollLast();
    }

    @Test(expected = NoSuchElementException.class)
    public void testPeeklLastEmptyArray() {
        ResizingDequeImpl d = new ResizingDequeImpl();
        d.peekLast();
    }

    @Test(expected = NoSuchElementException.class)
    public void testPeekFirstEmptyArray() {
        ResizingDequeImpl d = new ResizingDequeImpl();
        d.peekFirst();
    }

    @Test
    public void testIterator() {
        ResizingDequeImpl d = new ResizingDequeImpl();
        d.addFirst(1);
        d.addLast(3);

        Iterator<Integer> it = d.iterator();
        assertTrue(it.hasNext());
        assertEquals(1, (int)it.next());
        assertTrue(it.hasNext());
        assertEquals(3, (int)it.next());
    }

    @Test
    public void testNullElement() {
        ResizingDequeImpl d = new ResizingDequeImpl();
        d.addFirst(1);
        d.addLast(null);

        Iterator<Integer> it = d.iterator();
        assertTrue(it.hasNext());
        assertEquals(1, (int)it.next());
        assertTrue(it.hasNext());
        assertNull(it.next());
    }

    @Test
    public void testPollLastNullElement() {
        ResizingDequeImpl deque = new ResizingDequeImpl();
        deque.addFirst(1);
        deque.addLast(null);

        assertEquals(deque.pollLast(), null);
        assertEquals(deque.pollLast(), 1);
    }

    @Test
    public void testPollFirstNullElement() {
        ResizingDequeImpl deque = new ResizingDequeImpl();
        deque.addFirst(null);
        deque.addLast(1);

        assertEquals(deque.pollFirst(), 1);
        assertEquals(deque.size(), 1);
    }

    @Test(expected = NoSuchElementException.class)
    public void testIteratorNoNext() {
        ResizingDequeImpl d = new ResizingDequeImpl();
        d.addFirst(1);
        d.addLast(null);

        Iterator<Integer> it = d.iterator();
        it.next();
        it.next();
        it.next();
    }


}
