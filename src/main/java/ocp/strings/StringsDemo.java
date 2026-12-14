package ocp.strings;

/** Topic: Strings, text blocks, StringBuilder. Run: java src/main/java/ocp/strings/StringsDemo.java */
public class StringsDemo {
    public static void main(String[] args) {
        // 1. Strings are immutable: a "change" returns a NEW String
        String s = "java";
        s.toUpperCase();                       // result thrown away!
        System.out.println(s);                 // java
        System.out.println(s.toUpperCase());   // JAVA

        // 2. == compares references, equals() compares content
        String a = "ocp";
        String b = "ocp";
        String c = new String("ocp");
        System.out.println(a == b);            // true  (both from the string pool)
        System.out.println(a == c);            // false (new object on the heap)
        System.out.println(a.equals(c));       // true
        System.out.println(a == c.intern());   // true  (intern returns the pooled one)
        System.out.println("xx" == "x".repeat(2)); // false (computed at run time)

        // 3. Text blocks
        String json = """
                {
                  "exam": "OCP 21",
                  "questions": 50
                }
                """;
        System.out.print(json);

        // 4. Useful methods
        System.out.println("  hi  ".strip() + "|");              // hi|
        System.out.println(" ".isBlank());                       // true
        System.out.println("a,b,,c,,".split(",").length);        // 4 (trailing empties dropped)
        System.out.println(String.join("-", "x", "y", "z"));     // x-y-z
        System.out.println("Java".indexOf('a') + " " + "Java".lastIndexOf('a')); // 1 3
        System.out.println("Java".substring(1, 3));              // av (end index exclusive)

        // 5. StringBuilder is mutable and chains
        StringBuilder sb = new StringBuilder("abc");
        sb.append(1).append(true).insert(0, "X").reverse();
        System.out.println(sb);                                  // eurt1cbaX
        sb.setLength(3);
        System.out.println(sb);                                  // eur

        // 6. formatted()
        System.out.println("%5.2f|%-5d|%05d".formatted(3.14159, 42, 42)); // " 3.14|42   |00042"
    }
}
