import java.util.NoSuchElementException;

/*
 * Concept: FIFO Queue implemented using Singly Linked List with head (dequeue) & tail (enqueue) pointers.
 * Time Complexity: enqueue: O(1), dequeue: O(1), peek: O(1)
 * Space Complexity: O(n)
 */

public class LinkedListFIFOQueue {
    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public LinkedListFIFOQueue() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // Enqueue: addLast in O(1) using tail pointer
    public void enqueue(int e) {
        Node newNode = new Node(e);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // Dequeue: removeFirst in O(1) using head pointer
    public int dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot dequeue from empty LinkedListFIFOQueue.");
        }
        int value = head.data;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot peek empty LinkedListFIFOQueue.");
        }
        return head.data;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        LinkedListFIFOQueue queue = new LinkedListFIFOQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Front element (peek): " + queue.peek()); // 10
        System.out.println("Dequeued: " + queue.dequeue());           // 10
        System.out.println("Remaining size: " + queue.size());        // 2
    }
}
