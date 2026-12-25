package hellibrary.queue;

import hellibrary.linkedlist.Linklist;

public class Queue {
    private final Linklist list = new Linklist();

    public void enqueue(Object input) {
        list.addLast(input);
        System.out.println("Enqueued: " + input);
    }

    public Object dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return null;
        }
        Object data = list.removeFirst();
        System.out.println("Dequeued: " + data);
        return data;
    }

    public Object peek() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return null;
        }
        return list.getHead().stuff;
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.size();
    }

    public void display() {
        list.traversal();
    }
}
