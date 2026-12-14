# Predict the output

Cover the answers at the bottom, write down what you think happens (including
"does not compile"), then check. Score yourself per topic.

**1. Strings**
```java
String s = "a"; s.concat("b"); s += "c";
System.out.println(s);
```

**2. Strings**
```java
System.out.println("xx" == "x".repeat(2));
```

**3. Collections**
```java
List<Integer> l = new ArrayList<>(List.of(1, 2, 3));
l.remove(1);
System.out.println(l);
```

**4. Exceptions**
```java
static int f() { int x = 1; try { return x; } finally { x = 2; } }
System.out.println(f());
```

**5. Exceptions**
```java
public static void main(String[] args) {
    try { throw new Exception(); }
    catch (RuntimeException e) { }
}
```

**6. Streams**
```java
Stream.of("a", "b").peek(System.out::println);
```

**7. Lambdas**
```java
int x = 0;
Runnable r = () -> x++;
```

**8. Generics**
```java
List<Object> lo = new ArrayList<String>();
```

**9. Date and time**
```java
LocalDate d = LocalDate.of(2026, 1, 31);
d.plusMonths(1);
System.out.println(d);
```

**10. Concurrency**
```java
var f = CompletableFuture.supplyAsync(() -> 1);
f.thenApply(v -> v + 1);
System.out.println(f.join());
```

**11. Inheritance**
```java
class A { String name = "a"; String hi() { return "A"; } }
class B extends A { String name = "b"; String hi() { return "B"; } }
A obj = new B();
System.out.println(obj.name + obj.hi());
```

**12. Sealed types**
```java
sealed interface S permits X, Y {}
record X() implements S {}
record Y() implements S {}
static int f(S s) { return switch (s) { case X x -> 1; }; }
```

---

## Answers (scroll down)

&nbsp;

&nbsp;

&nbsp;

1. `ac`. `concat` returns a new String that was thrown away.
2. `false`. `repeat` builds the String at run time, so it is not the pooled literal.
3. `[1, 3]`. `remove(1)` with an int removes the **index**, not the value.
4. `1`. The return value is captured before `finally` changes `x`.
5. Compile error. `Exception` is checked: it is neither caught nor declared.
6. Prints nothing. There is no terminal operation, so the stream never runs.
7. Compile error. A captured local must be effectively final, and `x++` modifies it.
8. Compile error. Generics are invariant: `ArrayList<String>` is not a `List<Object>`.
9. `2026-01-31`. `LocalDate` is immutable and the result was ignored.
10. `1`. `thenApply` returns a **new** future; `f` itself is unchanged.
11. `aB`. Fields are chosen by the reference type (`A`); methods by the real object (`B`).
12. Compile error. The switch must cover `Y` too (not exhaustive).
