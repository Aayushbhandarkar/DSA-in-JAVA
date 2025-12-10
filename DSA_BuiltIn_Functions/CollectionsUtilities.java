// ✅ JAVA DSA USEFUL COLLECTION UTILITIES
// --------------------------------------

import java.util.*;

public class CollectionsUtilities {
    public static void main(String[] args) {

        LinkedList<Integer> linked = new LinkedList<>();
        linked.add(10);
        linked.add(20);
        linked.addFirst(5);
        linked.addLast(25);
        System.out.println(linked);

        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        System.out.println(stack.pop()); // removes top element

        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);
        queue.add(2);
        System.out.println(queue.poll()); // removes and returns head

        HashMap<String, Integer> map = new HashMap<>();
        map.put("Ayush", 100);
        map.put("Rohit", 90);
        System.out.println(map.get("Ayush")); // prints 100
    }
}
