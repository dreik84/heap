package org.example;

public class PriorityQ {
    private final Heap heap;

    public PriorityQ(int size) {
        heap = new Heap(size);
    }

    public boolean offer(int key) {
        return heap.insert(key);
    }

    public Node poll() {
        return heap.remove();
    }
}
