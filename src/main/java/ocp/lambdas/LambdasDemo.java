package ocp.lambdas;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.*;

/** Topic: functional interfaces, method references, effectively final. */
public class LambdasDemo {
    @FunctionalInterface
    interface TriFunction<A, B, C, R> { R apply(A a, B b, C c); }

    public static void main(String[] args) {
        Function<Integer, Integer> twice = x -> x * 2;
        Function<Integer, Integer> plus1 = x -> x + 1;
        System.out.println(twice.andThen(plus1).apply(5));   // 11: twice first
        System.out.println(twice.compose(plus1).apply(5));   // 12: plus1 first

        Predicate<String> empty = String::isEmpty;
        System.out.println(empty.negate().test("a"));        // true
        Supplier<List<String>> sup = ArrayList::new;          // constructor reference
        System.out.println(sup.get());                        // []
        BiFunction<Integer, Integer, Integer> add = Integer::sum;  // static method ref
        System.out.println(add.apply(2, 3));                  // 5
        UnaryOperator<String> up = String::toUpperCase;       // unbound instance method ref
        System.out.println(up.apply("ocp"));                  // OCP
        String prefix = "Dr. ";
        Function<String, String> bound = prefix::concat;      // bound instance method ref
        System.out.println(bound.apply("Who"));               // Dr. Who
        TriFunction<Integer, Integer, Integer, Integer> volume = (a, b, c) -> a * b * c;
        System.out.println(volume.apply(2, 3, 4));            // 24

        // Locals captured by a lambda must be effectively final.
        // int count = 0; Runnable r = () -> count++;   // does NOT compile
        AtomicInteger count = new AtomicInteger();
        Runnable r = count::incrementAndGet;                   // workaround: mutable holder
        r.run(); r.run();
        System.out.println(count.get());                       // 2

        // Primitive specialisations avoid boxing
        IntBinaryOperator mul = (a, b) -> a * b;
        System.out.println(mul.applyAsInt(6, 7));              // 42
        BinaryOperator<Integer> max = BinaryOperator.maxBy(Comparator.naturalOrder());
        System.out.println(max.apply(3, 8));                   // 8

        // Optional with lambdas
        Optional<String> o = Optional.of("java");
        System.out.println(o.map(String::length).filter(n -> n > 3).orElse(-1)); // 4
    }
}
