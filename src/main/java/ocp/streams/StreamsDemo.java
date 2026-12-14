package ocp.streams;

import java.util.*;
import java.util.stream.*;

/** Topic: streams, collectors, laziness, Optional. */
public class StreamsDemo {
    public static void main(String[] args) {
        List<String> words = List.of("apple", "banana", "avocado", "blueberry", "cherry");

        Map<Character, Long> byLetter = words.stream()
                .collect(Collectors.groupingBy(w -> w.charAt(0), TreeMap::new, Collectors.counting()));
        System.out.println(byLetter);                                                  // {a=2, b=2, c=1}
        System.out.println(words.stream().collect(Collectors.partitioningBy(w -> w.length() > 5)));
        System.out.println(words.stream().map(String::toUpperCase).collect(Collectors.joining(", ", "[", "]")));

        System.out.println(IntStream.rangeClosed(1, 5).sum());                         // 15
        System.out.println(Stream.iterate(1, x -> x * 2).limit(5).toList());           // [1, 2, 4, 8, 16]
        System.out.println(Stream.of(List.of(1, 2), List.of(3)).flatMap(List::stream).toList()); // [1, 2, 3]
        System.out.println(Stream.of(1, 2, 3, 4).reduce(0, Integer::sum));             // 10
        System.out.println(words.stream().mapToInt(String::length).average().getAsDouble());

        // Streams are LAZY: nothing runs without a terminal operation
        Stream.of("a", "b").peek(x -> System.out.println("never printed"));
        Stream.of("a", "b").peek(x -> System.out.println("peek " + x)).toList();  // toList() is terminal, so peek runs

        // A stream can be consumed only once
        Stream<String> once = words.stream();
        once.count();
        try { once.count(); } catch (IllegalStateException e) { System.out.println("stream already used"); }

        // toMap with duplicate keys needs a merge function
        try { Stream.of("a", "a").collect(Collectors.toMap(s -> s, s -> 1)); }
        catch (IllegalStateException e) { System.out.println("duplicate key"); }
        System.out.println(Stream.of("a", "a").collect(Collectors.toMap(s -> s, s -> 1, Integer::sum))); // {a=2}

        // Stream.toList() is unmodifiable; Collectors.toList() is not guaranteed either way
        try { words.stream().toList().add("x"); } catch (UnsupportedOperationException e) { System.out.println("toList() is immutable"); }

        // Optional results
        System.out.println(words.stream().filter(w -> w.startsWith("z")).findFirst().isPresent()); // false
        System.out.println(words.stream().max(Comparator.comparing(String::length)).get());        // blueberry

        // Sorting with limit
        System.out.println(words.stream().sorted(Comparator.reverseOrder()).limit(2).toList());    // [cherry, blueberry]
    }
}
