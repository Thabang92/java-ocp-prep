package ocp.oop;

import java.util.List;

/** Topic: records, sealed types, pattern matching, inheritance traps, enums. */
public class OopDemo {
    sealed interface Shape permits Circle, Rect, Square {}
    record Circle(double r) implements Shape {}
    record Rect(double w, double h) implements Shape {}
    record Square(double side) implements Shape {
        Square {                                   // compact constructor: validate here
            if (side <= 0) throw new IllegalArgumentException("side must be > 0");
        }
    }

    // Switch over a sealed type is exhaustive, so no default is needed.
    static double area(Shape s) {
        return switch (s) {
            case Circle c -> Math.PI * c.r() * c.r();
            case Rect(double w, double h) -> w * h;               // record pattern
            case Square sq when sq.side() > 100 -> -1;            // guard (order matters!)
            case Square sq -> sq.side() * sq.side();
        };
    }

    static class Animal {
        String name = "animal";
        String speak() { return "..."; }
        static String kind() { return "Animal"; }
    }
    static class Dog extends Animal {
        String name = "dog";                                      // hides, not overrides
        @Override String speak() { return "woof"; }
        static String kind() { return "Dog"; }                    // hides, not overrides
    }

    enum Level {
        LOW(1), HIGH(10);
        final int weight;
        Level(int weight) { this.weight = weight; }
    }

    interface Greeter { default String hi() { return "hi"; } }

    public static void main(String[] args) {
        for (Shape s : List.of(new Circle(1), new Rect(2, 3), new Square(4), new Square(200)))
            System.out.printf("%s -> %.2f%n", s, area(s));

        Animal a = new Dog();
        System.out.println(a.speak());    // woof   (methods are polymorphic)
        System.out.println(a.name);       // animal (fields are NOT polymorphic)
        System.out.println(Animal.kind()); // Animal (static: chosen by the reference type)

        Object o = 42;
        if (o instanceof Integer i && i > 40) System.out.println("big " + i);

        System.out.println(Level.valueOf("HIGH").weight + " " + Level.LOW.ordinal()); // 10 0
        System.out.println(new Greeter() {}.hi());

        System.out.println(new Rect(1, 2).equals(new Rect(1, 2)));   // true: records compare components
        try { new Square(-1); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
