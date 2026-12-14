# Java OCP Prep

A hands-on study project for the **Oracle Certified Professional: Java SE Developer** exam.
Every topic has a small runnable demo whose comments show the expected output and the
traps the exam likes to set. All examples here are original; use *Core Java* (Horstmann,
Volumes I and II) as the textbook and this project as the practice ground.

> Default target: **Java 21** (exam 1Z0-830). Change `maven.compiler.release` in `pom.xml`
> if you sit a different version, and check Oracle's exam page for the current objectives.

## How to run

No build tool needed (JDK 21+):

```bash
java src/main/java/ocp/strings/StringsDemo.java
```

With Maven:

```bash
mvn compile
java -cp target/classes ocp.strings.StringsDemo
```

## Study loop (per topic)

1. Read the matching topic in Core Java (find it by name in the table of contents;
   chapter numbers differ between editions).
2. **Predict** what the demo prints, run it, and compare.
3. Break the code on purpose (change a line, see the compiler error).
4. Do the questions in [`PREDICT.md`](PREDICT.md) for that topic. Aim for 80%+ before moving on.
5. Log every miss in [`notes/mistakes.md`](notes/mistakes.md).

## Topic map and progress

| Done | Topic | Demo | Core Java volume |
|------|-------|------|------------------|
| [ ] | Strings, text blocks, StringBuilder | `strings/StringsDemo` | Vol I |
| [ ] | Records, sealed types, pattern matching, enums, inheritance | `oop/OopDemo` | Vol I |
| [ ] | Exceptions, try-with-resources | `exceptions/ExceptionsDemo` | Vol I |
| [ ] | Collections, Comparator, sequenced collections | `collections/CollectionsDemo` | Vol I |
| [ ] | Generics and wildcards | `generics/GenericsDemo` | Vol I |
| [ ] | Lambdas, functional interfaces, method references | `lambdas/LambdasDemo` | Vol I |
| [ ] | Streams, collectors, Optional | `streams/StreamsDemo` | Vol II |
| [ ] | Concurrency, CompletableFuture, virtual threads | `concurrency/ConcurrencyDemo` | Vol I / II |
| [ ] | NIO.2 files and paths | `io/IoDemo` | Vol II |
| [ ] | Date and time API | `datetime/DateTimeDemo` | Vol II |
| [ ] | Localization | `i18n/LocalizationDemo` | Vol II |

## Not covered yet (add as you go)

Modules (`module-info.java`), JDBC, serialization, security, annotations and reflection,
`java.util.logging`. Check the current exam objectives and add a demo for each one that applies.

## Pushing to GitHub

```bash
git init -b main
git add . && git commit -m "Java OCP prep project"
git remote add origin https://github.com/Thabang92/<repo-name>.git
git push -u origin main
```
