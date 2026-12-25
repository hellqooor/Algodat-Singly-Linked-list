package hellibrary.tree;

import hellibrary.linkedlist.DoubleNode;

public class BinaryTree {
    private DoubleNode root = null;
    private int size = 0;

    public boolean isEmpty() {
        return root == null;
    }

    public int size() {
        return size;
    }

    public boolean insert(Comparable input) {
        if (isEmpty()) {
            root = new DoubleNode(input);
            size++;
            return true;
        }
        DoubleNode temp = root;
        while (true) {
            int c = compare(input, temp.stuff);
            if (c == 0) return false;
            DoubleNode next = c < 0 ? temp.prevNode : temp.nextNode;
            if (next == null) {
                if (c < 0) temp.prevNode = new DoubleNode(input);
                else temp.nextNode = new DoubleNode(input);
                size++;
                return true;
            }
            temp = next;
        }
    }

    public boolean search(Comparable input) {
        DoubleNode temp = root;
        while (temp != null) {
            int c = compare(input, temp.stuff);
            if (c == 0) return true;
            temp = c < 0 ? temp.prevNode : temp.nextNode;
        }
        return false;
    }

    public boolean delete(Comparable input) {
        DoubleNode parent = null;
        DoubleNode temp = root;
        while (temp != null && compare(input, temp.stuff) != 0) {
            parent = temp;
            temp = compare(input, temp.stuff) < 0 ? temp.prevNode : temp.nextNode;
        }
        if (temp == null) return false;

        // Dua anak: ganti dengan nilai terkecil di subtree kanan
        if (temp.prevNode != null && temp.nextNode != null) {
            DoubleNode target = temp;
            parent = temp;
            temp = temp.nextNode;
            while (temp.prevNode != null) {
                parent = temp;
                temp = temp.prevNode;
            }
            target.stuff = temp.stuff;
        }

        DoubleNode child = temp.prevNode != null ? temp.prevNode : temp.nextNode;
        if (parent == null) root = child;
        else if (parent.prevNode == temp) parent.prevNode = child;
        else parent.nextNode = child;
        size--;
        return true;
    }

    @SuppressWarnings("unchecked")
    private int compare(Comparable input, Object stuff) {
        return input.compareTo(stuff);
    }

    public int height() {
        return height(root);
    }

    private int height(DoubleNode n) {
        return n == null ? 0 : 1 + Math.max(height(n.prevNode), height(n.nextNode));
    }

    public void inorder() {
        inorder(root);
        System.out.println();
    }

    public void preorder() {
        preorder(root);
        System.out.println();
    }

    public void postorder() {
        postorder(root);
        System.out.println();
    }

    private void inorder(DoubleNode n) {
        if (n == null) return;
        inorder(n.prevNode);
        System.out.print("[" + n.stuff + "] ");
        inorder(n.nextNode);
    }

    private void preorder(DoubleNode n) {
        if (n == null) return;
        System.out.print("[" + n.stuff + "] ");
        preorder(n.prevNode);
        preorder(n.nextNode);
    }

    private void postorder(DoubleNode n) {
        if (n == null) return;
        postorder(n.prevNode);
        postorder(n.nextNode);
        System.out.print("[" + n.stuff + "] ");
    }
}
