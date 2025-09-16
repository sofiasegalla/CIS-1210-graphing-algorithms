
import java.util.*;

/**
 * @param <V>   {@inheritDoc}
 * @param <Key> {@inheritDoc}
 */
public class BinaryMinHeapImpl<Key extends Comparable<Key>, V> implements BinaryMinHeap<Key, V> {

    HashMap<V, Integer> map;
    ArrayList<Entry<Key, V>> heap;
    int size;
    boolean isEmpty;

    public BinaryMinHeapImpl() {
        map = new HashMap<V, Integer>();
        heap = new ArrayList<Entry<Key, V>>();

        heap.add(null); //1 indexing
        size = 0;
        isEmpty = true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int size() {
        return this.size;
    }

    @Override
    public boolean isEmpty() {
        return isEmpty;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean containsValue(V value) {
        return map.containsKey(value);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void add(Key key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Key is null.");
        }
        if (map.containsKey(value)) {
            throw new IllegalArgumentException("map contains key of value.");
        }
        isEmpty = false;
        size++;
        map.put(value, size);
        heap.add(new Entry<>(key, value));

        Entry<Key, V> last = heap.get(size);
        if (size > 1) {
            updateAdd(last);
        }
    }

    void updateAdd(Entry<Key, V> node) {
        Entry<Key, V> parent = getParent(node.value);

        if (node.key.compareTo(parent.key) < 0) {

            int indOne = map.get(node.value);
            int indTwo = map.get(parent.value);
            Collections.swap(heap, indOne, indTwo);
            map.replace(parent.value, indOne);
            map.replace(node.value, indTwo);

            if (getParent(node.value) != null) {
                updateAdd(node);
            }
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void decreaseKey(V value, Key newKey) {

        if (!containsValue(value)) {
            throw new NoSuchElementException("Value is not in the heap");
        }

        int index = map.get(value);
        Entry<Key, V> node = heap.get(index);

        if (newKey == null) {
            throw new IllegalArgumentException("Invalid new key.");
        }
        if (newKey.compareTo(node.key) > 0) {
            throw new IllegalArgumentException("Invalid new key.");
        }
        if (newKey.compareTo(node.key) == 0) {
            return;
        }

        node = new Entry<>(newKey, value);
        heap.set(index, node);

        if (getParent(node.value) != null) {
            if (size > 1) {
                updateAdd(node);
            }
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Entry<Key, V> peek() {
        if (size == 0) {
            throw new NoSuchElementException("Empty heap.");
        }
        return heap.get(1);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Entry<Key, V> extractMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap underflow");
        }
        Entry<Key, V> min = heap.get(1);
        Entry<Key, V> last = heap.get(size);

        if (size == 1) {
            map.remove(last.value);
            heap.remove(last);
            size = 0;
            isEmpty = true;
            return min;
        }
        map.remove(heap.get(1).value);
        map.replace(last.value, 1);
        heap.set(1, last);
        heap.remove(size);
        size--;
        minHeapify(last);
        return min;
    }


    private void minHeapify(Entry<Key, V> node) {

        Entry<Key, V> left = getLeftChild(node.value);
        Entry<Key, V> right = getRightChild(node.value);

        Entry<Key, V> smallest = node;
        if (left != null && left.key.compareTo(node.key) < 0) {
            smallest = left;
        }
        if (right != null && right.key.compareTo(smallest.key) < 0
                && right.key.compareTo(left.key) < 0) {
            smallest = right;
        }

        if (smallest.key.compareTo(node.key) != 0) {
            int indOne = map.get(node.value);
            int indTwo = map.get(smallest.value);
            Collections.swap(heap, indOne, indTwo);
            map.put(smallest.value, indOne);
            map.put(node.value, indTwo);

            minHeapify(node);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<V> values() {
        Set<V> values = map.keySet();
        return  values;
    }

    Entry<Key, V> getLeftChild(V value) {
        if (2 * map.get(value) >= heap.size()) {
            return null;
        }
        int index = 2 * map.get(value);
        return heap.get(index);
    }

    Entry<Key, V> getRightChild(V value) {
        if (2 * map.get(value) + 1 >= heap.size()) {
            return null;
        }
        int index = 2 * map.get(value) + 1;
        return heap.get(index);
    }

    Entry<Key, V> getParent(V value) {
        int index = (map.get(value)) / 2;
        return heap.get(index);
    }
}