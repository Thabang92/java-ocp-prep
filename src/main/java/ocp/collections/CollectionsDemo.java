package ocp.collections;

import java.util.*;

/** Topic: List/Map/Deque, immutable factories, Comparator, SequencedCollection (Java 21). */
public class CollectionsDemo {
    public static void main(String[] args) {
        // remove(int index) vs remove(Object)
        List<Integer> nums = new ArrayList<>(List.of(5, 3, 8, 1));
        nums.remove(Integer.valueOf(8));   // removes the VALUE 8
        nums.remove(0);                    // removes the element at INDEX 0 (the 5)
        System.out.println(nums);          // [3, 1]

        // Immutable factories
        try { List.of(1).add(2); } catch (UnsupportedOperationException e) { System.out.println("List.of is immutable"); }
        try { List.of(1, null); } catch (NullPointerException e) { System.out.println("List.of rejects null"); }
        List<Integer> fixed = Arrays.asList(1, 2, 3);   // fixed size, but set() works
        fixed.set(0, 9);
        try { fixed.add(4); } catch (UnsupportedOperationException e) { System.out.println("Arrays.asList: fixed size " + fixed); }

        // Map helpers
        Map<String, Integer> m = new TreeMap<>();
        m.merge("a", 1, Integer::sum);
        m.merge("a", 1, Integer::sum);
        m.computeIfAbsent("b", k -> 10);
        m.putIfAbsent("b", 99);
        System.out.println(m);             // {a=2, b=10}

        // TreeMap navigation
        TreeMap<Integer, String> t = new TreeMap<>(Map.of(1, "one", 5, "five", 9, "nine"));
        System.out.println(t.floorKey(6) + " " + t.ceilingKey(6) + " " + t.headMap(5) + " " + t.firstEntry());

        // Deque as stack and queue
        Deque<String> dq = new ArrayDeque<>();
        dq.push("a"); dq.push("b");        // stack: push adds at the FRONT
        System.out.println(dq.pop() + " " + dq.peek()); // b a
        dq.offer("c");                     // queue: offer adds at the END
        System.out.println(dq + " " + dq.pollLast()); // [a, c] c

        // Comparator chains
        List<String> w = new ArrayList<>(List.of("pear", "fig", "apple", "kiwi"));
        w.sort(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println(w);             // [fig, kiwi, pear, apple]

        // Never remove inside a for-each; use removeIf
        List<Integer> data = new ArrayList<>(List.of(1, 2, 3, 4));
        try { for (Integer i : data) if (i == 2) data.remove(i); }
        catch (ConcurrentModificationException e) { System.out.println("CME"); }
        data.removeIf(i -> i % 2 == 0);
        System.out.println(data);          // [1, 3]

        // Java 21 sequenced collections
        List<Integer> seq = new ArrayList<>(List.of(1, 2, 3));
        System.out.println(seq.getFirst() + " " + seq.getLast() + " " + seq.reversed()); // 1 3 [3, 2, 1]
    }
}
