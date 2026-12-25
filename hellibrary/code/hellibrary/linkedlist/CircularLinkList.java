package hellibrary.linkedlist;

import java.util.Objects;

public class CircularLinkList {
    Node head = null;
    Node tail = null;
    int size = 0;

    public boolean isEmpty() {
        return head == null;
    }

    public void autoinsert(Object input) {
        Node newNode = new Node(input);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
            tail.nextNode = head; 
        } else {
            newNode.nextNode = head;
            head = newNode;
            tail.nextNode = head; 
        }
        size++;
    }

    public void addLast(Object input) {
        Node newNode = new Node(input);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
            tail.nextNode = head;
        } else {
            tail.nextNode = newNode;
            tail = newNode;
            tail.nextNode = head; 
        }
        size++;
    }

    public boolean delete(Object input) {
        if (isEmpty()) {
            System.out.println("Empty");
            return false;
        }

        Node temp = head;
        Node prev = null;

        if (Objects.equals(head.stuff, input)) {
            if (head == tail) { 
                head = null;
                tail = null;
            } else {
                head = head.nextNode;
                tail.nextNode = head; 
            }
            System.out.println("Data " + input + " deleted");
            size--;
            return true;
        }

        do {
            prev = temp;
            temp = temp.nextNode;
            if (Objects.equals(temp.stuff, input)) {
                prev.nextNode = temp.nextNode;
                if (temp == tail) {
                    tail = prev; 
                }
                tail.nextNode = head; 
                System.out.println("Data " + input + " deleted");
                size--;
                return true;
            }
        } while (temp != head);

        System.out.println("Data " + input + " doesn't exist.");
        return false;
    }

    public int size() {
        return size;
    }

    public void traversal() {
        if (isEmpty()) {
            System.out.println("No data yet");
            return;
        }
        System.out.print("Circular Data : ");
        Node temp = head;
        do {
            System.out.print("[" + temp.stuff + "] -> ");
            temp = temp.nextNode;
        } while (temp != head);
        System.out.println("(back to head: " + head.stuff + ")");
    }
}
