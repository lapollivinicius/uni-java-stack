package advanced.collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class Stk {

    /* STACK
    *  - STACK is legacy extends vector
    */

    public static void main(String[] args) {

        // ==================== STACK ====================

        // LIFO (Last In, First Out)
        // The last element inserted is the first one removed.

        // Recommended: Use Deque instead of the legacy Stack class.
        Deque<String> stack = new ArrayDeque<>();

        // Insert element at the top
        stack.push("A");
        stack.push("B");
        stack.push("C");

        // Remove and return the top element
        stack.pop(); // Throws exception if empty

        // Retrieve the top element without removing it
        stack.peek(); // Returns null if empty

        // Other methods
        stack.size();
        stack.isEmpty();
        stack.contains("A");
        stack.clear();

        // Stack is a legacy class that extends Vector.
        // Prefer ArrayDeque for stack operations.

        Stack<String> legacyStack = new Stack<>();

        // Insert element
        legacyStack.push("A");

        // Remove and return the top element
        legacyStack.pop(); // Throws exception if empty

        // Retrieve the top element
        legacyStack.peek(); // Throws exception if empty

        // Search for an element (1-based position from the top)
        legacyStack.search("A"); // Returns -1 if not found

        // Check if empty
        legacyStack.empty();

        // Other methods
        legacyStack.size();
        legacyStack.contains("A");
        legacyStack.clear();

    }

}
