// Topic - 002 | Java and development tools
// What - Java is a programming language. A JDK supplies tools to compile and run Java
// programs.
// Why - You need the correct tools before you can test your code.
// Run from this topic folder after the JDK 25 setup in JavaAndTools.
// Compile - javac -d /tmp/learn-java-classes JavaAndTools.java
// Run - java -cp /tmp/learn-java-classes JavaAndTools
// Create the output directory first. See JavaAndTools for Windows commands.

// Use JDK 25 for this repository. JDK means Java Development Kit. It contains the compiler
// and a runtime. JRE means Java Runtime Environment. It includes libraries and the JVM. JVM
// means Java Virtual Machine. It executes Java bytecode.
// The compiler javac translates a .java source file into a .class bytecode file. The java
// command runs that bytecode on a JVM. The same compatible bytecode can run on different
// operating systems with suitable JVMs.
// Download a JDK 25 build for your operating system and processor from
// https://adoptium.net/temurin/releases/?version=25 . Choose JDK, not just JRE. Install the
// package or extract the archive outside this repository.
// Set JAVA_HOME to the JDK home directory that contains bin. On macOS an archive normally
// has Contents/Home inside it. Add its bin directory to PATH.
// macOS/Linux terminal example (replace the path first): export
// JAVA_HOME="/absolute/path/to/jdk-25/home" then export PATH="$JAVA_HOME/bin:$PATH" .
// Windows Command Prompt example (replace the path first): set "JAVA_HOME=C:\Java\jdk-25" then
// set "PATH=%JAVA_HOME%\bin;%PATH%" .
// These terminal changes apply to the current session. Use the operating system environment
// settings if you want them to persist. Open a new terminal after changing those settings.
// Run java -version and javac -version. Both versions must start with 25.
// If they differ, correct PATH before continuing.
// A terminal is enough. In an IDE such as Eclipse or NetBeans, select JDK 25 as the project
// JDK and set its output directory outside this repository.
// Create /tmp/learn-java-classes with mkdir -p on macOS/Linux. On Windows create
// %TEMP%\learn-java-classes with mkdir and use that path in the commands. Run the commands
// from this topic folder.
// The starter class and main structure is explained in FirstProgram. println displays text.

public class JavaAndTools {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        showBuildSteps();
        describeLabWorkflow();
        checkRuntime();
    }

    // Example 1
    static void showBuildSteps() {
        // Simple example: show the Java build process.
        System.out.println("Source -> javac -> Bytecode -> JVM");
    }
    // Output (JDK 25)
    // Source -> javac -> Bytecode -> JVM

    // Example 2
    static void describeLabWorkflow() {
        // Real-life example: the JDK lets a student build a lab program.
        System.out.println("Write the lab program with a text editor.");
        System.out.println("Compile with javac, then run with java.");
    }
    // Output (JDK 25)
    // Write the lab program with a text editor.
    // Compile with javac, then run with java.

    // Example 3
    static void checkRuntime() {
        // This property reports the Java version used to run this class.
        System.out.println(System.getProperty("java.specification.version"));
        // Use javac -version in the terminal to check the compiler separately.
    }
    // Output (JDK 25)
    // 25
}

/*
Common mistakes
Installing only a JRE does not provide javac.
A different Java installation earlier in PATH can select the wrong version.
Run the class name without .java or .class.
*/
