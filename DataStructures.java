import java.util.NoSuchElementException;

/**
 * Basic data structures written from scratch: singly linked list, stack and queue.
 * Compile and run:  javac DataStructures.java && java DataStructures
 */
public class DataStructures {

    /** Singly linked list of ints. */
    static class LinkedList {
        private static class Node {
            int value;
            Node next;
            Node(int value) { this.value = value; }
        }

        private Node head;
        private int size;

        void addFirst(int value) {
            Node node = new Node(value);
            node.next = head;
            head = node;
            size++;
        }

        void addLast(int value) {
            Node node = new Node(value);
            if (head == null) {
                head = node;
            } else {
                Node current = head;
                while (current.next != null) current = current.next;
                current.next = node;
            }
            size++;
        }

        /** Removes the first node holding 'value'; returns true if one was removed. */
        boolean remove(int value) {
            if (head == null) return false;
            if (head.value == value) {
                head = head.next;
                size--;
                return true;
            }
            Node current = head;
            while (current.next != null && current.next.value != value) current = current.next;
            if (current.next == null) return false;
            current.next = current.next.next;
            size--;
            return true;
        }

        boolean contains(int value) {
            for (Node n = head; n != null; n = n.next) if (n.value == value) return true;
            return false;
        }

        void reverse() {
            Node previous = null, current = head;
            while (current != null) {
                Node next = current.next;
                current.next = previous;
                previous = current;
                current = next;
            }
            head = previous;
        }

        int size() { return size; }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder("[");
            for (Node n = head; n != null; n = n.next) {
                sb.append(n.value);
                if (n.next != null) sb.append(" -> ");
            }
            return sb.append("]").toString();
        }
    }

    /** Stack (last in, first out) backed by a growing array. */
    static class Stack {
        private int[] data = new int[4];
        private int size;

        void push(int value) {
            if (size == data.length) data = java.util.Arrays.copyOf(data, size * 2);
            data[size++] = value;
        }

        int pop() {
            if (size == 0) throw new NoSuchElementException("stack is empty");
            return data[--size];
        }

        int peek() {
            if (size == 0) throw new NoSuchElementException("stack is empty");
            return data[size - 1];
        }

        boolean isEmpty() { return size == 0; }
    }

    /** Queue (first in, first out) backed by a circular array. */
    static class Queue {
        private int[] data = new int[4];
        private int head, size;

        void enqueue(int value) {
            if (size == data.length) {
                int[] bigger = new int[size * 2];
                for (int i = 0; i < size; i++) bigger[i] = data[(head + i) % data.length];
                data = bigger;
                head = 0;
            }
            data[(head + size) % data.length] = value;
            size++;
        }

        int dequeue() {
            if (size == 0) throw new NoSuchElementException("queue is empty");
            int value = data[head];
            head = (head + 1) % data.length;
            size--;
            return value;
        }

        boolean isEmpty() { return size == 0; }
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.addLast(2);
        list.addLast(3);
        list.addFirst(1);
        System.out.println("List: " + list);
        check(list.size() == 3 && list.contains(2), "list add/contains");
        list.reverse();
        System.out.println("Reversed: " + list);
        check(list.remove(2) && !list.contains(2) && !list.remove(99), "list remove");

        Stack stack = new Stack();
        for (int i = 1; i <= 10; i++) stack.push(i);
        check(stack.pop() == 10 && stack.peek() == 9, "stack order");

        Queue queue = new Queue();
        for (int i = 1; i <= 10; i++) queue.enqueue(i);
        check(queue.dequeue() == 1 && queue.dequeue() == 2, "queue order");

        System.out.println("All checks passed.");
    }
}
