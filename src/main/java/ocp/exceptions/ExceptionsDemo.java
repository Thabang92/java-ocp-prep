package ocp.exceptions;

/** Topic: try-with-resources, suppressed exceptions, finally traps, multi-catch. */
public class ExceptionsDemo {
    static class Res implements AutoCloseable {
        final String name;
        Res(String name) { this.name = name; System.out.println("open " + name); }
        @Override public void close() {
            System.out.println("close " + name);
            throw new IllegalStateException("close failed " + name);
        }
    }

    static class AppException extends Exception {          // checked: must be declared or caught
        AppException(String m, Throwable cause) { super(m, cause); }
    }

    static int finallyDoesNotChangeReturn() {
        int x = 1;
        try { return x; } finally { x = 2; }                // returns 1: value was already copied
    }

    @SuppressWarnings("finally")
    static int finallyReturnSwallows() {
        try { throw new RuntimeException("lost"); }
        finally { return 2; }                               // overrides the exception!
    }

    static void wrap() throws AppException {
        try { Integer.parseInt("abc"); }
        catch (NumberFormatException e) { throw new AppException("bad input", e); }
    }

    public static void main(String[] args) {
        // Resources close in REVERSE order; close() exceptions are added as suppressed
        try (Res a = new Res("A"); Res b = new Res("B")) {
            System.out.println("body");
            throw new RuntimeException("body failed");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            for (Throwable t : e.getSuppressed()) System.out.println("suppressed: " + t.getMessage());
        }

        System.out.println(finallyDoesNotChangeReturn());   // 1
        System.out.println(finallyReturnSwallows());        // 2

        try { Object o = "text"; Integer i = (Integer) o; }
        catch (ClassCastException | NullPointerException e) { // multi-catch: no subclass pairs allowed
            System.out.println("multi-catch: " + e.getClass().getSimpleName());
        }

        try { wrap(); }
        catch (AppException e) { System.out.println(e.getMessage() + " <- " + e.getCause().getClass().getSimpleName()); }

        // Catch the most specific type FIRST; a broader catch before it will not compile.
        try { int[] arr = new int[1]; arr[2] = 1; }
        catch (ArrayIndexOutOfBoundsException e) { System.out.println("AIOOBE"); }
        catch (RuntimeException e) { System.out.println("other"); }
    }
}
