# Learn Java

Learn Java through standalone examples and exercises aligned with East West University’s CSE110 Object Oriented Programming course. The lessons start with console programs and progress through object-oriented programming, concurrency, JavaFX, and JDBC.

## Run your first program

Install **JDK 25** and check that `java -version` and `javac -version` both report version 25. See [JavaAndTools.java](01-java-basics/JavaAndTools.java) for `JAVA_HOME` and `PATH` setup.

Run these commands from the repository root on macOS or Linux.

```sh
cd 01-java-basics
classes="$(mktemp -d)"
javac -d "$classes" FirstProgram.java
java -cp "$classes" FirstProgram
```

Run these commands from the repository root in Windows Command Prompt.

```bat
cd 01-java-basics
set "classes=%TEMP%\learn-java-classes"
if not exist "%classes%" mkdir "%classes%"
javac -d "%classes%" FirstProgram.java
java -cp "%classes%" FirstProgram
```

The first line of output is `Hello, Java!`. For other lessons, run from the lesson’s folder and use the filename and class name shown in its header. Compile one lesson at a time because names such as `Practice` and `Solutions` are reused across folders. The examples use `javac` and `java` directly and keep compiled files outside the repository.

## Study the lessons

1. Open the PDF notes in the topic folder and follow the lesson order in the [CSE110 curriculum checklist](CSE110-CHECKLIST.md#folder-index).
2. Read and run the Java examples. The file headers show how to run each program and where to find any sample input.
3. Attempt the exercises in `Practice.java`, then compare your work with the matching answers in `Solutions.java`.

| Topic folder | Covers | Notes |
| --- | --- | --- |
| [01 Java basics](01-java-basics/) | Variables, types, strings, operators, and console I/O | [PDF](01-java-basics/01-java-basics-notes.pdf) |
| [02 Control flow](02-control-flow/) | Conditionals, `switch`, and loops | [PDF](02-control-flow/02-control-flow-notes.pdf) |
| [03 Methods and arrays](03-methods-and-arrays/) | Parameters, return values, overloading, and arrays | [PDF](03-methods-and-arrays/03-methods-and-arrays-notes.pdf) |
| [04 Classes and objects](04-classes-and-objects/) | Fields, methods, constructors, and `static` members | [PDF](04-classes-and-objects/04-classes-and-objects-notes.pdf) |
| [05 Encapsulation and references](05-encapsulation-and-references/) | Private fields, references, immutability, and object arrays | [PDF](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf) |
| [06 Inheritance and polymorphism](06-inheritance-and-polymorphism/) | Subclasses, overriding, dynamic binding, and casting | [PDF](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf) |
| [07 Abstract classes and interfaces](07-abstract-classes-and-interfaces/) | Abstract methods, interfaces, and natural ordering | [PDF](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf) |
| [08 Exceptions and file I/O](08-exceptions-and-file-io/) | Exception handling, resource management, and text files | [PDF](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf) |
| [09 Generics and collections](09-generics-and-collections/) | Generic types and methods, wildcards, and `ArrayList` | [PDF](09-generics-and-collections/09-generics-and-collections-notes.pdf) |
| [10 Multithreading](10-multithreading/) | Threads, executors, synchronization, and locks | [PDF](10-multithreading/10-multithreading-notes.pdf) |
| [11 Nested classes and lambdas](11-nested-classes-and-lambda/) | Inner and anonymous classes, functional interfaces, and lambdas | [PDF](11-nested-classes-and-lambda/11-nested-classes-and-lambda-notes.pdf) |
| [12 JavaFX](12-javafx/) | Stages, scenes, layouts, controls, and event handling | [PDF](12-javafx/12-javafx-notes.pdf) |
| [13 Databases and JDBC](13-database-jdbc/) | SQL, JDBC connections, prepared statements, and CRUD | [PDF](13-database-jdbc/13-database-jdbc-notes.pdf) |

The checklist also outlines a planned [Student Record Management System mini-project](CSE110-CHECKLIST.md#14-mini-project).

## VS Code workspace

Open the repository root as a folder in VS Code with the **Extension Pack for Java** installed. The checked-in [workspace settings](.vscode/settings.json) select JDK 25, include JARs under `lib/`, and point to a local OpenJFX installation. Adjust `java.configuration.runtimes` and the OpenJFX entry in `java.project.referencedLibraries` to match your machine.

The [launch configuration](.vscode/launch.json) adds **Topic 116 - JavaFX Application Thread** to **Run and Debug**. Set its `--module-path` to the directory containing your OpenJFX JARs. Use the integrated terminal for the single-file commands above.

## JavaFX examples

Use OpenJFX 25 for [chapter 12](12-javafx/) and [JavaFXApplicationThread.java](10-multithreading/JavaFXApplicationThread.java). Get the SDK for your operating system and CPU, then set `fx` to its `lib` directory. The example below uses the JAR directory configured on the original workspace. Run from the repository root in a macOS or Linux shell.

```sh
cd 12-javafx
fx="$HOME/Library/Java/openjfx-25.0.5.1"
classes="$(mktemp -d)"
javac --module-path "$fx" --add-modules javafx.controls -d "$classes" ApplicationStageScene.java
java --module-path "$fx" --add-modules javafx.controls --enable-native-access=javafx.graphics \
  -cp "$classes" ApplicationStageScene
```

Close the **Campus notices** window to exit.

## JDBC examples

The [JDBC lessons](13-database-jdbc/) use H2 2.3.232 as an in-memory database. Download the [H2 JAR](https://repo.maven.apache.org/maven2/com/h2database/h2/2.3.232/h2-2.3.232.jar) and save it outside the repository. The commands below use the macOS path from the lesson headers. Set `driver` to your copy of the JAR and run from the repository root.

```sh
cd 13-database-jdbc
driver="/private/tmp/learn-java-build/jdbc13/h2-2.3.232.jar"
classes="$(mktemp -d)"
javac -d "$classes" BasicCrud.java
java -cp "$classes:$driver" BasicCrud
```

The program creates, updates, and deletes a sample student record. On Windows, separate the class directory and driver JAR with `;` in `-cp`.
