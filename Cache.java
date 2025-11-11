import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Cache<T> {
    private final int capacity;
    private final Map<T, Node<T>> cacheMap;
    private Node<T> head;
    private Node<T> tail;

    private int size;

    private class Node<E> {
        E val;
        Node<E> next;
        Node<E> prev;

        Node(E val) {
            this.val = val;
        }
    }

    public Cache(int capacity) {
        this.capacity = capacity;
        this.cacheMap = new HashMap<>();
    }

    public void add(T item) {
        Objects.requireNonNull(item);
        Node<T> node = cacheMap.get(item);
        if (node != null) {
            moveToFront(node);
            return;
        }
        node = new Node<>(item);
        addFront(node);
        size++;
        if (size > capacity) {
            if (tail == null)
                return;
            Node<T> toRemove = tail;
            cacheMap.remove(toRemove.val);
            unlink(toRemove);
            size--;
        }
    }

    public boolean remove(T item) {
        Objects.requireNonNull(item);
        Node<T> node = cacheMap.remove(item);
        if (node == null)
            return false;
        unlink(node);
        size--;
        return true;
    }

    public boolean exists(T item) {
        return cacheMap.containsKey(item);
    }

    public T getFirst() {
        return head == null ? null : head.val;
    }

    public T getLast() {
        return tail == null ? null : tail.val;
    }

    public T getItemByIndex(int i) {
        if (i < 0 || i >= size)
            throw new IndexOutOfBoundsException();
        Node<T> cur = head;
        for (int idx = 0; idx < i; idx++) {
            cur = cur.next;
        }
        return cur.val;
    }

    //

    private void addFront(Node<T> node) {
        node.prev = null;
        node.next = head;
        if (head != null)
            head.prev = node;
        head = node;
        if (tail == null)
            tail = node;
    }

    private void moveToFront(Node<T> node) {
        if (node == head)
            return;
        unlink(node);
        addFront(node);
    }

    private void unlink(Node<T> node) {
        if (node.prev != null)
            node.prev.next = node.next;
        else
            head = node.next;
        if (node.next != null)
            node.next.prev = node.prev;
        else
            tail = node.prev;
        node.next = node.prev = null;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }

    public String Preview() {
        StringBuilder preview = new StringBuilder();
        Node<T> cur = head;
        while (cur != null) {
            preview.append(cur.val);
            if (cur.next != null)
                preview.append(" <-> ");
            cur = cur.next;
        }
        return preview.toString();
    }
}
