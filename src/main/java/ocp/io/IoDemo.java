package ocp.io;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Stream;

/** Topic: NIO.2 Path and Files. */
public class IoDemo {
    public static void main(String[] args) throws IOException {
        // Path operations never touch the disk
        Path p = Path.of("/a/b/../c/./d.txt");
        Path n = p.normalize();
        System.out.println(n + " " + n.getFileName() + " " + n.getNameCount());   // /a/c/d.txt d.txt 3
        System.out.println(Path.of("/a/b").relativize(Path.of("/a/c/d")));        // ../c/d
        System.out.println(Path.of("/a/b").resolve("c"));                          // /a/b/c
        System.out.println(Path.of("/a/b").resolve("/x"));                         // /x (absolute wins)

        Path dir = Files.createTempDirectory("ocp");
        Path f = dir.resolve("notes.txt");
        Files.writeString(f, "line1\nline2\nline3\n");
        System.out.println(Files.readAllLines(f));                                 // [line1, line2, line3]

        // Files.lines/walk/list return streams that MUST be closed
        try (Stream<String> lines = Files.lines(f)) {
            System.out.println(lines.filter(l -> l.endsWith("2")).toList());       // [line2]
        }

        Path copy = dir.resolve("copy.txt");
        Files.copy(f, copy);
        try { Files.copy(f, copy); }
        catch (FileAlreadyExistsException e) { System.out.println("already exists"); }
        Files.copy(f, copy, StandardCopyOption.REPLACE_EXISTING);                  // option avoids the exception

        try (Stream<Path> walk = Files.walk(dir)) {
            System.out.println(walk.count());                                      // 3 (dir + 2 files)
        }
        System.out.println(Files.size(f) + " bytes, exists=" + Files.exists(f));

        // Clean up: delete children before the parent
        try (Stream<Path> walk = Files.walk(dir)) {
            walk.sorted(Comparator.reverseOrder()).forEach(x -> x.toFile().delete());
        }
        System.out.println("deleted=" + Files.notExists(dir));
    }
}
