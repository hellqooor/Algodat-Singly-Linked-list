package hellibrary.linkedlist;

import java.util.Objects;

public class DoublyLinkedlist {
    DoubleNode head = null;
    DoubleNode tail = null;
    int size = 0;

    public boolean isEmpty() {
        return head == null;
    }

    public void autoinsert(Object input) {
        DoubleNode newNode = new DoubleNode(input);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.nextNode = head;
            head.prevNode = newNode;
            head = newNode;
        }
        size++;
    }

    public void addLast(Object input) {
        DoubleNode newNode = new DoubleNode(input);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.nextNode = newNode;
            newNode.prevNode = tail;
            tail = newNode;
        }
        size++;
    }

    public boolean delete(Object input) {
        if (isEmpty()) {
            System.out.println("Empty");
            return false;
        }

        DoubleNode temp = head;
        while (temp != null && !Objects.equals(temp.stuff, input)) {
            temp = temp.nextNode;
        }

        if (temp == null) {
            System.out.println("Data " + input + " doesn't exist.");
            return false;
        }

        if (temp == head) {
            head = head.nextNode;
            if (head != null) {
                head.prevNode = null;
            } else {
                tail = null; 
            }
        } 
        else if (temp == tail) {
            tail = tail.prevNode;
            tail.nextNode = null;
        } 
        else {
            temp.prevNode.nextNode = temp.nextNode;
            temp.nextNode.prevNode = temp.prevNode;
        }

        size--;
        System.out.println("Data " + input + " deleted");
        return true;
    }

    public int size() {
        return size;
    }

    public void traversal() {
        if (isEmpty()) {
            System.out.println("No data yet");
            return;
        }
        System.out.print("Data (Forward): null <- ");
        DoubleNode temp = head;
        while (temp != null) {
            System.out.print("[" + temp.stuff + "] <-> ");
            temp = temp.nextNode;
        }
        System.out.println("null");
    }
}
