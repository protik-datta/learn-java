/*
 * TOPIC       : Programming, programming languages, Java, JDK/JRE/JVM, setup, execution
 * DESCRIPTION : Your first Java program and everything that happens when you run it.
 * PURPOSE     : Understand the tools before writing serious code.
 * RUN         : javac FirstProgram.java
 *               java FirstProgram
 */

/*
 * 1. PROGRAMMING: giving a computer exact, ordered instructions to solve a problem.
 *    Input -> Processing -> Output. An ordered solution in plain words is an "algorithm".
 *
 * 2. LANGUAGES: a CPU runs only machine code (0s and 1s).
 *    Low level  : machine code, assembly (tied to one kind of CPU).
 *    High level : C, Java, Python (readable; must be translated).
 *    Compiler translates the whole source first; interpreter executes it step by step.
 *
 * 3. JAVA: a high-level, object-oriented, statically typed language (Sun, 1995; now Oracle).
 *    "Write once, run anywhere": the same bytecode runs on any OS that has a JVM.
 *    Used in Android, banking, and large server applications.
 *
 * 4. JVM  = Java Virtual Machine: loads and runs bytecode. Differs per operating system.
 *    JRE  = JVM + standard libraries: enough to RUN programs.
 *    JDK  = JRE + development tools (javac, jar, javadoc): needed to WRITE programs.
 *
 * 5. INSTALLATION:
 *    a) Install a JDK 8 build (Oracle JDK 8 or Eclipse Temurin 8).
 *    b) Set JAVA_HOME to the JDK folder and add its "bin" folder to PATH.
 *    c) Open a NEW terminal and check: javac -version   and   java -version
 *    With a newer JDK, "javac --release 8 File.java" enforces Java 8 rules.
 *
 * 6. EXECUTION FLOW:
 *    FirstProgram.java --javac--> FirstProgram.class (bytecode) --java (JVM)--> output
 *    The JVM interprets bytecode and compiles busy parts to machine code (JIT).
 *
 * COMMON MISTAKES
 *    - "java FirstProgram.class": give the class name only -> java FirstProgram
 *    - File name differs from the public class name: compilation fails.
 *    - "javac is not recognized": PATH does not contain the JDK bin folder.
 */

package java_fundamentals;

public class FirstProgram {
  public static void main(String[] args) {
    // Simple example: one instruction. Statements end with a semicolon.
    System.out.println("Hello, world!");

    // Practical example: input data -> processing -> output, executed top to bottom.
    int theoryCredit = 3;
    double labCredit = 1.5;
    double totalCredit = theoryCredit + labCredit;

    System.out.println("Total credit: " + totalCredit);
  }
}

/**
 * Expected output:
 * Hello, world!
 * Total credit: 4.5
 */
