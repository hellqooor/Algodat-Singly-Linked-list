package hellibrary.linkedlist;

import java.util.Objects;

public class Linklist {
    private Node head = null;
    private Node tail = null;
    private int size = 0;

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return size;
    }

    public Node getHead() {
        return head;
    }

    public void setHead(Node newHead) {
        head = newHead;
        tail = null;
        size = 0;
        for (Node n = head; n != null; n = n.nextNode) {
            tail = n;
            size++;
        }
    }

    public void autoinsert(Object input) {
        Node newNode = new Node(input);
        newNode.nextNode = head;
        head = newNode;
        if (tail == null) tail = newNode;
        size++;
    }

    public void addLast(Object input) {
        Node newNode = new Node(input);
        if (isEmpty()) {
            head = newNode;
        } else {
            tail.nextNode = newNode;
        }
        tail = newNode;
        size++;
    }

    public void specinsert(Object input, int index) {
        if (index < 0 || index > size) {
            System.out.println("Index doesn't exist");
        } else if (index == 0) {
            autoinsert(input);
        } else if (index == size) {
            addLast(input);
        } else {
            Node temp = head;
            for (int i = 0; i < index - 1; i++) temp = temp.nextNode;
            Node newNode = new Node(input);
            newNode.nextNode = temp.nextNode;
            temp.nextNode = newNode;
            size++;
        }
    }

    /** Mengambil data paling depan, atau null jika list kosong. */
    public Object removeFirst() {
        if (isEmpty()) return null;
        Object data = head.stuff;
        head = head.nextNode;
        if (head == null) tail = null;
        size--;
        return data;
    }

    public boolean delete(Object input) {
        if (isEmpty()) {
            System.out.println("Empty");
            return false;
        }
        if (Objects.equals(head.stuff, input)) {
            removeFirst();
            System.out.println("Data " + input + " deleted");
            return true;
        }
        Node temp = head;
        while (temp.nextNode != null && !Objects.equals(temp.nextNode.stuff, input)) {
            temp = temp.nextNode;
        }
        if (temp.nextNode == null) {
            System.out.println("Data " + input + " doesn't exist.");
            return false;
        }
        if (temp.nextNode == tail) tail = temp;
        temp.nextNode = temp.nextNode.nextNode;
        size--;
        System.out.println("Data " + input + " deleted");
        return true;
    }

    public int search(Object input) {
        int position = 0;
        for (Node temp = head; temp != null; temp = temp.nextNode) {
            if (Objects.equals(temp.stuff, input)) {
                System.out.println("Data " + input + " is in the index " + position);
                return position;
            }
            position++;
        }
        System.out.println("Data " + input + " didn't exist");
        return -1;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (Node n = head; n != null; n = n.nextNode) {
            if (n != head) sb.append(", ");
            sb.append(n.stuff);
        }
        return sb.append("]").toString();
    }

    public void traversal() {
        if (isEmpty()) {
            System.out.println("No data yet");
            return;
        }
        System.out.print("Data : ");
        for (Node temp = head; temp != null; temp = temp.nextNode) {
            System.out.print("[" + temp.stuff + "] -> ");
        }
        System.out.println("null");
    }
}
