import hellibrary.queue.Queue;
import hellibrary.stack.Stack;

public class MainStackQueue {
    public static void main(String[] args) {
        System.out.println("=== STACK (LIFO) ===");
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();
        System.out.println("Peek: " + stack.peek());
        System.out.println("Size: " + stack.size());
        stack.pop();
        stack.display();
        while (!stack.isEmpty()) stack.pop();
        stack.pop(); // uji stack kosong

        System.out.println("\n=== QUEUE (FIFO) ===");
        Queue queue = new Queue();
        queue.enqueue("Andi");
        queue.enqueue("Budi");
        queue.enqueue("Citra");
        queue.display();
        System.out.println("Peek: " + queue.peek());
        System.out.println("Size: " + queue.size());
        queue.dequeue();
        queue.display();
        while (!queue.isEmpty()) queue.dequeue();
        queue.dequeue(); // uji queue kosong
    }
}
