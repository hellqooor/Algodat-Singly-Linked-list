import hellibrary.linkedlist.CircularLinkList;
import hellibrary.linkedlist.DoublyLinkedlist;
import hellibrary.linkedlist.Linklist;

public class MainLinkedList {
    public static void main(String[] args) {
        System.out.println("=== SINGLY LINKED LIST ===");
        Linklist list = new Linklist();
        list.autoinsert("B");
        list.autoinsert("A");
        list.addLast("D");
        list.specinsert("C", 2);
        list.traversal();
        list.search("C");
        list.search("Z");
        list.delete("A");
        list.delete("Z");
        list.specinsert("X", 10); // uji index salah
        list.traversal();
        System.out.println("Size: " + list.size());

        System.out.println("\n=== DOUBLY LINKED LIST ===");
        DoublyLinkedlist doubly = new DoublyLinkedlist();
        doubly.autoinsert(20);
        doubly.autoinsert(10);
        doubly.addLast(30);
        doubly.traversal();
        doubly.delete(20);
        doubly.delete(99);
        doubly.traversal();
        System.out.println("Size: " + doubly.size());

        System.out.println("\n=== CIRCULAR LINKED LIST ===");
        CircularLinkList circular = new CircularLinkList();
        circular.autoinsert(2);
        circular.autoinsert(1);
        circular.addLast(3);
        circular.traversal();
        circular.delete(1);
        circular.delete(99);
        circular.traversal();
        System.out.println("Size: " + circular.size());
    }
}
