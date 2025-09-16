
import java.util.*;

public class ResizingDequeImpl<E> implements ResizingDeque<E> {

    E[] deque;
    private int firstInd;
    int lastInd;
    int filled;
    boolean isFull;
    boolean isEmpty;

    public ResizingDequeImpl() {
        this.deque = (E[]) new Object[2];
        firstInd = 0;
        lastInd = 0;
        filled = 0;
        isFull = false;
        isEmpty = true;
    }

    @Override
    public int size() {
        return filled;
    }

    @Override
    public E[] getArray() {
        return deque;
    }

    @Override
    public void addFirst(E e) {
        if (isEmpty) {
            isFull = false;
            deque[firstInd] = e;
            filled++;
            isEmpty = false;
            return;
        } else if (isFull) {
            increaseDeque();
        }

        if (firstInd == 0) {
            firstInd = deque.length - 1;
        } else {
            firstInd--;
        }
        deque[firstInd] = e;
        filled++;

        if (deque.length == filled) {
            isFull = true;
        }
    }
    @Override
    public void addLast(E e) {
        //check to see if empty or full
        if (isEmpty) {
            lastInd = 0;
            deque[0] = e;
            filled++;
            isEmpty = false;
            isFull = false;
            return;
        } else if (isFull) {
            increaseDeque();
        }

        //fill the array with the index in the correct position depending on head/tail
        if (deque[lastInd] != null) {
            if (lastInd == (deque.length - 1)) {
                lastInd = 0;
            } else {
                lastInd++;
            }
        }
        deque[lastInd] = e;
        filled++;

        //check to see if array will be filled for next addition
        if (deque.length == filled) {
            isFull = true;
        }
    }

    void increaseDeque() {
        int oldSize = deque.length;
        E[] resize = (E[]) new Object[oldSize * 2];

        //takes care of wrap around for resize
        for (int i = 0; i < oldSize; i++) {
            resize[i] = deque[(firstInd + i) % oldSize];
        }

        isFull = false;
        firstInd = 0;
        lastInd = oldSize - 1;
        deque = resize;
    }


    @Override
    public E pollFirst() {
        if (isEmpty) {
            throw new NoSuchElementException("deque is empty.");
        }
        int len = deque.length;
        E first = deque[firstInd];

        deque[firstInd] = null;
        firstInd++;
        filled--;
        isFull = false;

        if ((len / 4) > filled - 1 && deque.length > 2) {
            decreaseDeque(firstInd, len);
        }
        if (firstInd > len - 1) {
            firstInd = 0;
        }

        if (filled == 0) {
            isEmpty = true;
            firstInd = 0;
            lastInd = 0;
        }

        return first;
    }

    @Override
    public E pollLast() {
        if (isEmpty) {
            throw new NoSuchElementException("deque is empty.");
        }

        int len = deque.length;
        E last = deque[lastInd];

        deque[lastInd] = null;
        filled--;
        isFull = false;
        if ((len / 4) > filled && deque.length > 2) {
            decreaseDeque(lastInd, len);
        }
        if (lastInd <= 0) {
            lastInd = len - 1;
        } else {
            lastInd--;
        }

        if (filled == 0) {
            isEmpty = true;
            firstInd = 0;
            lastInd = 0;
        }
        return last;
    }

    void decreaseDeque(int index, int length) {
        E[] resize = (E[]) new Object[length / 2];
        for (int i = 0; i < length / 2; i++) {
            if (firstInd + i >= length) {
                resize[i] = deque[(firstInd + i) % (length / 2)];
            } else {
                resize[i] = deque[(firstInd + i)];
            }

        }
        firstInd = 0;
        lastInd = filled;
        deque = resize;
    }

    @Override
    public E peekFirst() {
        if (isEmpty) {
            throw new NoSuchElementException("deque is empty.");
        }
        return deque[firstInd];
    }

    @Override
    public E peekLast() {
        if (isEmpty) {
            throw new NoSuchElementException("deque is empty.");
        }
        return deque[lastInd];
    }

    @Override
    public Iterator<E> iterator() {
        Iterator<E> it = new DequeIterator(deque, firstInd, filled);
        return it;
    }

    int getFirstInd() {
        return firstInd;
    }

    int getLastInd() {
        return lastInd;
    }

    void setDeque(E[] arr) {
        isEmpty = false;
        deque = arr;
    }

    void setLastInd(int lastInd) {
        this.lastInd = lastInd;
    }

    void setFirstInd(int firstInd) {
        this.firstInd = firstInd;
    }

    void setFilled(int fill) {
        filled = fill;
        if (filled == deque.length) {
            isFull = true;
        }
    }

    class DequeIterator implements Iterator<E> {

        private E[] deque;
        int firstInd;
        int filled;

        public DequeIterator(E[] deque, int firstInd, int filled) {
            this.deque = deque;
            this.firstInd = firstInd;
            this.filled = filled;
        }

        @Override
        public boolean hasNext() {
            if (firstInd + 1 >= deque.length) {
                return !(deque[0] == null && filled == 0);
            } else {
                return !(deque[firstInd + 1] == null && filled == 0);
            }
        }

        @Override
        public E next() {
            if (hasNext() && filled != 0) {
                E curr = deque[firstInd];
                if (firstInd + 1 >= deque.length) {
                    firstInd = 0;
                } else {
                    firstInd++;
                }
                filled--;
                return curr;
            } else {
                throw new NoSuchElementException("No next node.");
            }
        }
    }
}
