import java.util.NoSuchElementException;

/*
 * Concept: Doubly linked list where tail.next = head and head.prev = tail.
 * Time Complexity: addFirst: O(1), addLast: O(1), removeFirst: O(1), removeLast: O(1)
 * Space Complexity: O(n)
 */

public class CircularDoublyLinkedList {
    private static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private int size;

    public CircularDoublyLinkedList() {
        this.head = null;
        this.size = 0;
    }

    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            head = newNode;
            head.next = head;
            head.prev = head;
        } else {
            Node tail = head.prev;
            newNode.next = head;
            newNode.prev = tail;
            head.prev = newNode;
            tail.next = newNode;
            head = newNode;
        }
        size++;
    }

    public void addLast(int data) {
        addFirst(data);
        head = head.next; // Advance head so new node becomes tail
    }

    public int removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot remove from empty CircularDoublyLinkedList.");
        }
        int data = head.data;
        if (size == 1) {
            head = null;
        } else {
            Node tail = head.prev;
            head = head.next;
            head.prev = tail;
            tail.next = head;
        }
        size--;
        return data;
    }

    public int removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot remove from empty CircularDoublyLinkedList.");
        }
        if (size == 1) {
            return removeFirst();
        }
        Node tail = head.prev;
        int data = tail.data;
        Node newTail = tail.prev;
        newTail.next = head;
        head.prev = newTail;
        size--;
        return data;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return size;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Circular List Empty");
            return;
        }
        Node curr = head;
        System.out.print("Circular List: ");
        do {
            System.out.print("[" + curr.data + "] <-> ");
            curr = curr.next;
        } while (curr != head);
        System.out.println("(Head)");
    }

    public static void main(String[] args) {
        CircularDoublyLinkedList cdll = new CircularDoublyLinkedList();
        cdll.addFirst(20);
        cdll.addFirst(10);
        cdll.addLast(30);
        cdll.display(); // Circular List: [10] <-> [20] <-> [30] <-> (Head)

        cdll.removeFirst();
        cdll.removeLast();
        cdll.display(); // Circular List: [20] <-> (Head)
    }
}
