package advanced.collections;

import java.util.*;

public class QeD {

    /* QUEUE
    *  - First in First Out
    *  - Q -> to readAll objects with this behavior
    *  DEQUE
    *   - Last in First Out
    *  - D -> to unlist objects but with a inverse behaviour
    *
    */

    public static void main(String[] args) {

        // FIFO (First In, First Out)
        // Elements are inserted at the end and removed from the beginning.

        Queue<String> queue = new LinkedList<>();

        // Add elements
        queue.add("A");
        queue.offer("B");

        // Remove and return the first element
        queue.remove(); // Throws exception if empty
        queue.poll();   // Returns null if empty

        // Retrieve the first element without removing it
        queue.element(); // Throws exception if empty
        queue.peek();    // Returns null if empty

        // Other methods
        queue.size();
        queue.isEmpty();
        queue.contains("A");
        queue.clear();

        // Double-Ended Queue
        // Allows insertion and removal at both ends.

        Deque<String> deque = new ArrayDeque<>();

        // Insert elements
        deque.addFirst("A");
        deque.addLast("B");
        deque.offerFirst("C");
        deque.offerLast("D");

        // Remove elements
        deque.removeFirst(); // Throws exception if empty
        deque.removeLast();  // Throws exception if empty
        deque.pollFirst();   // Returns null if empty
        deque.pollLast();    // Returns null if empty

        // Retrieve elements without removing them
        deque.getFirst();  // Throws exception if empty
        deque.getLast();   // Throws exception if empty
        deque.peekFirst(); // Returns null if empty
        deque.peekLast();  // Returns null if empty

        // Stack operations (LIFO)
        deque.push("A"); // Insert at the beginning
        deque.pop();     // Remove from the beginning
        deque.peek();    // Retrieve the first element

        // Other methods
        deque.size();
        deque.isEmpty();
        deque.contains("A");
        deque.clear();

    }

}
