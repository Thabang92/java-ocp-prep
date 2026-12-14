package ocp.generics;

import java.util.*;

/** Topic: generics, wildcards (PECS), bounded types, erasure. */
public class GenericsDemo {
    static class Box<T extends Comparable<T>> {
        private final T value;
        Box(T value) { this.value = value; }
        boolean biggerThan(Box<T> other) { return value.compareTo(other.value) > 0; }
    }

    // Producer Extends: you can READ Numbers, you cannot add
    static double sum(List<? extends Number> list) {
        double total = 0;
        for (Number n : list) total += n.doubleValue();
        return total;
    }

    // Consumer Super: you can ADD Integers, reads only give Object
    static void fill(List<? super Integer> list) { list.add(1); list.add(2); }

    static <T extends Comparable<T>> T max(List<T> list) {
        T best = list.get(0);
        for (T x : list) if (x.compareTo(best) > 0) best = x;
        return best;
    }

    public static void main(String[] args) {
        System.out.println(sum(List.of(1, 2.5, 3L)));      // 6.5

        List<Object> objs = new ArrayList<>();
        fill(objs);
        System.out.println(objs);                          // [1, 2]

        System.out.println(max(List.of(3, 9, 4)));         // 9
        System.out.println(new Box<>("pear").biggerThan(new Box<>("apple"))); // true

        // Generics are invariant: this will NOT compile
        //   List<Number> ln = new ArrayList<Integer>();
        // Erasure: type arguments vanish at run time
        System.out.println(new ArrayList<String>().getClass() == new ArrayList<Integer>().getClass()); // true

        // Wildcard list is read-only (except null)
        List<?> unknown = List.of("a", "b");
        Object first = unknown.get(0);
        System.out.println(first);
        // unknown.add("c");   // does NOT compile

        // Diamond with var
        var map = new HashMap<String, List<Integer>>();
        map.computeIfAbsent("k", k -> new ArrayList<>()).add(7);
        System.out.println(map);                           // {k=[7]}
    }
}
