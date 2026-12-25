package hellibrary.stack;

import hellibrary.linkedlist.Linklist;

public class Stack {
    private final Linklist list = new Linklist();

    public void push(Object input) {
        list.autoinsert(input);
    }

    public Object pop() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return null;
        }
        Object data = list.removeFirst();
        System.out.println("Popped: " + data);
        return data;
    }

    public Object peek() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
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
