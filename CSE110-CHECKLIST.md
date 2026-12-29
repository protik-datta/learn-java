# EWU CSE110 curriculum checklist

Source is the 12-page EWU *CSE110 Object Oriented Programming* Summer 2026 outline, `CSE_110_CourseOutline_Summer2026.pdf`. The local copy is at `/Users/protik/Downloads/CSE_110_CourseOutline_Summer2026.pdf`. Pages 2–9 cover lectures and outcomes. Pages 9–10 cover labs and the project.

**Workspace toolchain** — All phases use JDK 25. JavaFX programs use OpenJFX 25. This workspace choice supersedes the version in the outline on page 11.

The course has 3 theory credits and 1.5 lab credits, with three hours a week for each over 13 weeks. EWU lists CSE103 as its prerequisite. This repo starts with the basics so a first-time programmer can follow it independently.

**How to read this checklist.** L1–L23 are outline lectures. Lab 1–8 follow the sequence in the outline. MP is the mini project. 📘 marks a prerequisite and explains why it is needed. Related details share a lesson when they serve one main concept. File numbering starts at `T01` inside each folder. An ID ending in `A` is an added lesson; it takes the next file number in its folder, in table order. Each folder also has `Practice.java`, `Solutions.java`, and `<folder>-notes.pdf`.

## Folder index

| Phase | Folder | Teaching IDs | Lessons | Progress when written |
|---:|---|---|---:|---|
| 01 | [01-java-basics](#01-java-basics) | 001–012 | 12 | Verified |
| 02 | [02-control-flow](#02-control-flow) | 013–021 | 9 | Verified |
| 03 | [03-methods-and-arrays](#03-methods-and-arrays) | 022–032A | 12 | Pending |
| 04 | [04-classes-and-objects](#04-classes-and-objects) | 033–044 | 12 | Pending |
| 05 | [05-encapsulation-and-references](#05-encapsulation-and-references) | 045–056 | 12 | Pending |
| 06 | [06-inheritance-and-polymorphism](#06-inheritance-and-polymorphism) | 057–069 | 13 | Pending |
| 07 | [07-abstract-classes-and-interfaces](#07-abstract-classes-and-interfaces) | 070–079 | 10 | Pending |
| 08 | [08-exceptions-and-file-io](#08-exceptions-and-file-io) | 080–098 | 19 | Pending |
| 09 | [09-generics-and-collections](#09-generics-and-collections) | 099–111 | 13 | Pending |
| 10 | [10-multithreading](#10-multithreading) | 112–120 | 9 | Pending |
| 11 | [11-nested-classes-and-lambda](#11-nested-classes-and-lambda) | 121–127 | 8 | Pending |
| 12 | [12-javafx](#12-javafx) | 128–134 | 7 | Pending |
| 13 | [13-database-jdbc](#13-database-jdbc) | 135–139 | 5 | Pending |
| 14 | [14-mini-project](#14-mini-project) | 140–147 | 8 | Pending |

Use current files and the latest verification report for progress after this snapshot. The teaching list has 149 entries. IDs 148–161 track labs, outcomes, and project deliverables.

## 01-java-basics

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 001 | **Course overview and programming fundamentals** · `T01_CourseAndProgramming.java`. Course objectives, theory and lab structure, programming, input/processing/output, identifying what a problem asks for. | L1 |
| 002 | **Java and development tools** · `T02_JavaAndTools.java`. Java, JDK/JRE/JVM, source and bytecode, platform independence, JDK 25 installation and version checks, terminal or IDE. | L1 |
| 003 | **First Java program** · `T03_FirstProgram.java`. Source filename, class, `main`, statements, braces, semicolons, comments, `javac`, `java`, basic compile errors. | L1, Lab 1 |
| 004 | **Identifiers, variables, and constants** · `T04_VariablesAndConstants.java`. Names and keywords, declaration, initialization, assignment and reassignment, `final`. | L1, Lab 1 |
| 005 | **Primitive types and literals** · `T05_PrimitiveTypes.java`. `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`, basic sizes and ranges, numeric suffixes, character and boolean literals. | L1, Lab 1 |
| 006 | **Basic strings and text comparison** · `T06_Strings.java`. Declaration, literals, concatenation, escapes, `char` versus `String`, `equals()` for content and why `==` can give the wrong answer for matching text. | 📘 Text is needed for console input, object fields, file I/O, and JavaFX. |
| 007 | **Arithmetic and assignment operators** · `T07_Arithmetic.java`. Arithmetic, integer division, remainder, compound assignment, increment/decrement, expression order and precedence. | L1, Lab 1 |
| 008 | **Relational and logical operators** · `T08_RelationalAndLogical.java`. Equality, inequality, ordering comparisons, AND/OR/NOT, boolean expressions. | L2, Lab 1 |
| 009 | **Basic type conversion** · `T09_TypeConversion.java`. Automatic numeric conversion, explicit casts, loss of fractions, compatible assignments. | 📘 Numeric calculations and method arguments require compatible types. |
| 010 | **Console output** · `T10_ConsoleOutput.java`. `print`, `println`, basic `printf`, variables and expressions. | Lab 1 |
| 011 | **Console input with Scanner** · `T11_ConsoleInput.java`. Read whole numbers, decimals, words and full lines. Explain the leftover newline and give one line about the import. | Lab 1 |
| 012 | **Elementary programming problems** · `T12_ElementaryProblems.java`. Identify inputs, select types, translate a formula, display and check results with sample inputs. | Lab 1 |

## 02-control-flow

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 013 | **If** · `T01_IfStatement.java`. Boolean conditions, conditional execution, and what happens when the condition is false. | L2, Lab 1 |
| 014 | **If-else and the ternary operator** · `T02_IfElseAndTernary.java`. True and false branches. Briefly show `condition ? valueIfTrue : valueIfFalse` for selecting a value. | L2, Lab 1 |
| 015 | **Else-if ladder** · `T03_ElseIfLadder.java`. Multiple conditions, evaluation order, first matching branch, optional final else. | L2, Lab 1 |
| 016 | **Nested conditions** · `T04_NestedConditions.java`. Dependent decisions, which else belongs to each if, braces and indentation. | L2, Lab 1 |
| 017 | **Switch** · `T05_SwitchStatement.java`. `switch`, `case`, `default`, `break`, fall-through. | L2, Lab 1 |
| 018 | **While** · `T06_WhileLoop.java`. Initialization, condition, counter update, zero iterations and infinite loops. | L2, Lab 2 |
| 019 | **Do-while** · `T07_DoWhileLoop.java`. Body before condition, at least one iteration, simple repeated input. | L2, Lab 2 |
| 020 | **For** · `T08_ForLoop.java`. Initialization, condition, update, ascending and descending counters, accumulator, ordinary `break` and `continue`, boundaries. | L2, Lab 2 |
| 021 | **Nested loops** · `T09_NestedLoops.java`. Outer and inner loops, execution order, rows and columns, number and character patterns. | Lab 2 |

## 03-methods-and-arrays

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 022 | **Defining and calling methods**. Purpose, declaration, name, body, call, basic signature. | L2, Lab 2 |
| 023 | **Parameters and arguments**. Formal parameters, actual arguments, single and multiple parameters, order, types, copying primitive values. | L2, Lab 2 |
| 024 | **Void and value-returning methods**. `void`, return types, `return`, storing and using a result. | L2, Lab 2 |
| 025 | **Local variables and method scope**. Local, parameter, and block scope. | 📘 Supports class scope in L5 and shadowing in L22. |
| 026 | **Method overloading**. Same name with different parameter counts or types. Return type alone cannot distinguish overloads. | L6, taught early for the later overriding comparison |
| 027 | **Java library methods**. Calling existing methods, `Math.sqrt`, `pow`, `abs`, `max`, `min`, basic String methods. | Lab 2 |
| 028 | **Creating and initializing arrays**. Purpose, declaration, allocation, initializer, default values. | L2, Lab 2 |
| 029 | **Array elements**. Zero-based indexing, reading, updating, length, invalid indexes. | L2, Lab 2 |
| 030 | **Traversing arrays**. Ordinary and enhanced for loops, reading and displaying elements. | L2, Lab 2 |
| 031 | **Processing array data and array library methods**. Sum, average, minimum, maximum, matching count, finding an element with a loop. `Arrays.toString`, `sort`, `copyOf`, `fill`, `equals`, and `System.arraycopy`. | Lab 2 |
| 032 | **Arrays with methods**. Passing, processing, changing elements through a method, returning an array. | L2, Lab 2 |
| 032A | **Two-dimensional arrays**. Declaration, creation, initializer, row and column access, nested-loop traversal, row and column sums, `Arrays.deepToString`, passing to methods. | 📘 L2 and Lab 2 say "arrays"; 2D arrays included for safety. |

## 04-classes-and-objects

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 033 | **OOP principles**. Organizing code around objects, introductory encapsulation, inheritance, polymorphism, and abstraction. | L2 |
| 034 | **Classes and objects**. Class, object, state, behavior, modeling a real object. | L3, Lab 3 |
| 035 | **Defining a class**. Declaration, name, data fields, methods. | L3, Lab 3 |
| 036 | **Creating objects**. `new`, instances, multiple objects with independent state. | L3, Lab 3 |
| 037 | **Constructors**. Purpose, name, when called, compiler-provided default constructor, explicit no-argument constructor. | L3 |
| 038 | **Parameterized constructors**. Parameters, setting initial field values, overloaded constructors. | L3 |
| 039 | **Object reference variables**. Reference types, declaration, assignment, using a reference to reach an object. | L3 |
| 040 | **Accessing object fields**. Dot operator, reading and updating fields on different objects. | L3 |
| 041 | **Accessing object methods**. Instance method declaration, calls through an object, arguments and return values. | L3 |
| 042 | **Reference fields and defaults**. Primitive and reference fields, numeric zero, false, zero character, null, local variable initialization rule. | L4 |
| 043 | **Instance and static variables**. Per-object variables, shared class variables, access and observing shared changes. | L4 |
| 044 | **Instance and static methods**. Calling both kinds, static access rules, choosing which kind to use. | L4 |

## 05-encapsulation-and-references

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 045 | **Private fields and encapsulation**. Restricting access, public methods, protecting state, maintainability. | L4 |
| 046 | **Getters**. Naming and returning private data through controlled read access. | L4 |
| 047 | **Setters**. Parameters, changing private fields, simple validation. | L4 |
| 048 | **Primitive and reference variables**. Copying a value or a reference, shared objects and changes, null. | L4 |
| 049 | **Primitive and object arguments**. Pass-by-value for a primitive value or an object reference. | L5 |
| 050 | **Changing objects inside methods**. Modifying the referenced object, reassigning the parameter, observing the difference after return. | L5 |
| 051 | **Creating object arrays**. Declaration, allocation, initially null elements, creating objects for individual elements. | L5, Lab 3 |
| 052 | **Processing object arrays**. Access, traversal, method calls, searching and calculations with fields. | L5, Lab 3 |
| 053 | **Immutable objects and classes**. Mutable versus immutable state, private fields, preventing changes after construction, defensive copies where needed. | L5 |
| 054 | **Class variable scope**. Local, parameter, instance and static variable scope, repeated names. | L5 |
| 055 | **The this keyword**. Current object, fields, parameter name conflicts, constructor calls with `this()`. | L5 |
| 056 | **Class associations**. HAS-A, one-to-one, one-to-many and many-to-many, aggregation versus composition, modeling relationships with references and arrays. | Lab 4 |

Class Test 1 follows the CO1 material in L5.

## 06-inheritance-and-polymorphism

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 057 | **Inheritance and subclasses**. Superclass, subclass, `extends`, IS-A, inherited fields and methods. | L6, Lab 5 |
| 058 | **Superclass constructors**. Constructor execution order, implicit call, explicit `super()`, arguments. | L6 |
| 059 | **Superclass methods**. `super` and calling an accessible inherited method to reuse behavior. | L6 |
| 060 | **Method overriding**. Instance methods, matching signatures, compatible return types, visibility, `@Override`. | L6 |
| 061 | **Overloading and overriding**. Parameters, inheritance, compile-time selection, runtime dispatch. | L6 |
| 062 | **Object and toString()**. Common superclass, inherited behavior, returning useful object text. | L7 |
| 063 | **Polymorphism**. Superclass references to different subclass objects, polymorphic arguments. | L7, Lab 5 |
| 064 | **Dynamic binding**. Declared type, actual object type, runtime selection of an overridden method. | L7 |
| 065 | **Upcasting**. Automatic conversion to a superclass reference type and available members. | L7 |
| 066 | **Downcasting**. Why the explicit cast is required, `instanceof`, invalid casts. | L7 |
| 067 | **Protected visibility**. Access to superclass fields and methods from subclasses, basic package access context. | L8 |
| 068 | **Final classes**. Using `final` to prevent subclassing. | L8 |
| 069 | **Final methods**. Preventing overriding while allowing accessible inherited calls. | L8 |

## 07-abstract-classes-and-interfaces

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 070 | **Abstract classes**. Abstraction, declaration, instantiation restriction, fields, constructors, concrete methods. | L9, Lab 6 |
| 071 | **Abstract methods**. Declaration without a body and the implementation obligation for concrete subclasses. | L9 |
| 072 | **Using abstract classes**. Extend, implement, instantiate the concrete subclass, use an abstract class reference. | L9, Lab 6 |
| 073 | **Defining interfaces**. Shared behavior, declaration, abstract method signatures, interface constants. | L10, Lab 6 |
| 074 | **Implementing interfaces**. `implements`, required public methods, implementing multiple interfaces. | L10, Lab 6 |
| 075 | **Interface references**. Reference declaration, assignment of implementing objects, calling common methods. | L10 |
| 076 | **Natural ordering with Comparable**. Natural order, implementing `Comparable` for a class, selecting a comparison field. Briefly explain the type argument. | L11 |
| 077 | **Implementing compareTo()**. Negative, zero, positive results, ordering custom objects in an array. | L11 |
| 078 | **Cloneable**. `Cloneable`, inherited `clone()`, separate copy, shallow state, copying referenced mutable data where needed. Briefly explain required exception syntax. | L11 |
| 079 | **Concrete classes, abstract classes, and interfaces**. Compare instantiation, fields, constructors, method implementation, inheritance and implementation. Note that Java 25 interfaces can also have `default` and `static` methods with bodies. | L11 |

Class Test 2 follows the CO2 material in L11.

## 08-exceptions-and-file-io

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 080 | **Exception handling**. What an exception is, interrupted execution, benefits of separating error handling from ordinary work. | L12, Lab 7 |
| 081 | **Error and Exception**. Basic `Throwable` hierarchy, serious failures and conditions an application may handle. | L12 |
| 082 | **Checked and unchecked exceptions**. Compiler requirements and examples using `IOException`, `ArithmeticException`, `NullPointerException`, `ArrayIndexOutOfBoundsException`, and `NumberFormatException`. | L12 |
| 083 | **Declaring exceptions**. `throws` in method headers, caller responsibility, multiple declared types where needed. | L12 |
| 084 | **Throwing exceptions**. Built-in exception objects, messages, `throw` versus `throws`. | L12 |
| 085 | **Try-catch**. Matching handlers, multiple catch blocks, catch order, continuing after handling. | L12, Lab 7 |
| 086 | **Exception propagation**. Passing a failure to calling methods, a short explanation of the call stack, finding a handler, unhandled exceptions. | L13 |
| 087 | **Exception details**. `getMessage()`, `toString()`, `printStackTrace()`, reading basic diagnostic information. | L13 |
| 088 | **Finally**. Cleanup after ordinary and exceptional completion. | L13 |
| 089 | **When to use exceptions**. Unexpected failures and validation with conditions for ordinary input decisions. | L13 |
| 090 | **Chained exceptions**. Catch a failure and throw a new exception with the original as its cause, `getCause()`. | L13 |
| 091 | **File and directory properties**. Relative and absolute paths, `File`, existence, type, size and access permissions. | L14, Lab 7 |
| 092 | **Creating directories**. `mkdir()`, `mkdirs()`, checking success. | L14 |
| 093 | **Renaming and deleting files and directories**. `renameTo()`, `delete()`, return values, empty directories. Work on temporary examples outside the repo. | L14 |
| 094 | **Writing with PrintWriter**. Opening a text file, writing text and numbers on lines, closing. | L14, Lab 7 |
| 095 | **Try-with-resources**. Declare resources and close them automatically on success or failure. | L14 |
| 096 | **Reading files with Scanner**. Opening a file, reading words, lines and numbers, closing. | L14, Lab 7 |
| 097 | **How Scanner reads**. Tokens, default whitespace, `hasNext()`, `hasNextLine()`, `hasNextInt()`, token and line input. | L14 |
| 098 | **Replacing text in a file**. Read, find and replace matching text, write and check the result. | L14 |

## 09-generics-and-collections

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 099 | **Wrappers and autoboxing**. Primitive values and wrappers such as `Integer`, `Double`, `Character`, `Boolean`. Boxing and unboxing. | 📘 Generic type arguments require reference types. |
| 100 | **Generics and their benefits**. Type safety, compile-time checks, reliability, readability, fewer casts. | L15, L16 |
| 101 | **Using generic classes**. Give type arguments, create objects, work with different types and read the notation. | L15 |
| 102 | **Defining generic classes**. `<T>`, fields, constructor, getter and setter. | L15 |
| 103 | **Generic interfaces**. Declare signatures, implement an interface, use an implementation with a chosen type. | L15 |
| 104 | **Generic methods**. Type parameters, arguments, return types, calls with different types. | L16 |
| 105 | **Bounded types**. An `extends` bound, a `Number` example, operations that the bound allows. | L16 |
| 106 | **Raw types**. Backward compatibility, missing type arguments, unchecked warnings, type mixing risks. | L16 |
| 107 | **Generic wildcards**. Why invariant types need wildcards, `<?>`, `<? extends T>`, `<? super T>`, basic read/write rules. Use a generic class already introduced for examples. | L17 |
| 108 | **Type erasure**. Compilation and runtime type information, different type arguments sharing a runtime class. | L17 |
| 109 | **Generic restrictions**. Primitive type arguments, `new T()`, generic type-parameter arrays, runtime type checks, erased signature conflicts, class type parameters in static fields. | L17 |
| 110 | **Collections basics**. Dynamic size, arrays and collections, basic `Collection`/`List` concepts, generic element types. | Lab 7 |
| 111 | **ArrayList operations**. Add, get, set, remove, size, find, traverse, store custom objects. | Lab 7 |

## 10-multithreading

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 112 | **Threads**. Main thread, single- and multithreaded execution, concurrent tasks, variable ordering. | L18 |
| 113 | **Runnable tasks**. Implement `Runnable`, define `run()`, create a task. | L18 |
| 114 | **Creating threads**. `Thread` with a task, `start()` versus direct `run()`, multiple threads. | L18 |
| 115 | **Controlling threads**. `sleep`, `join`, `interrupt`, `isAlive`, `yield`, `setPriority` (a hint only, no guaranteed order), `InterruptedException`. | L19 |
| 116 | **JavaFX Application Thread**. Identify the UI thread, schedule a UI update from a worker with `Platform.runLater()`, and use only the OpenJFX 25 setup required to run the example. Explain any unavoidable early syntax in one line. | L19, with the approved Liang-style clarification |
| 117 | **Thread pools**. Fixed pool, `ExecutorService`, running multiple tasks, reuse and shutdown. | L19 |
| 118 | **Race conditions**. Shared data, concurrent updates, lost updates, critical sections. | L20 |
| 119 | **Synchronized methods and blocks**. Shared lock object, instance synchronization, blocking conflicting updates. | L20 |
| 120 | **Explicit locks**. `Lock`, `ReentrantLock`, acquire and release with `finally`. | L20 |

## 11-nested-classes-and-lambda

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 121 | **Nested classes**. Enclosing class, nested declarations, grouping related classes, inner versus static nested. | L21 |
| 122 | **Inner classes**. Declare a non-static inner class, create it from an enclosing instance, access enclosing state. | L21, L22, Lab 4 |
| 123 | **Static nested classes**. Declaration, construction, static member access and instance access through an object. | L21, L22 |
| 123A | **Local and anonymous classes**. Declaring a class inside a method, anonymous implementation of an interface, access to effectively final locals, comparison with lambdas. | L21, Lab 4 |
| 124 | **Shadowing**. Locals and fields with the same name, inner and outer fields, `this`, `OuterClass.this`. | L22 |
| 125 | **Functional interfaces**. Single abstract method, representing an operation, `@FunctionalInterface`. | L23 |
| 126 | **Lambda expressions**. Arrow, zero/one/multiple parameters, expression and block bodies, returns, effectively final local variables. | L23 |
| 127 | **Lambda applications**. Calculation, testing a condition, processing an `ArrayList`, running a task, shortening an interface implementation. | L23 |

Class Test 3 follows the CO3 material in L23.

## 12-javafx

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 128 | **Application, Stage, and Scene**. OpenJFX 25 setup, `Application`, `launch()`, `start()`, stage and scene, showing a window. | Lab 8 |
| 129 | **Basic layouts**. Arrange controls with `HBox`, `VBox`, and `GridPane`, spacing and alignment. | Lab 8 |
| 130 | **Label**. Create, display and update text. | Lab 8 |
| 131 | **Button**. Create, set text, add to a layout. | Lab 8 |
| 132 | **TextField**. Create, accept input, `getText()`, clear. | Lab 8 |
| 133 | **Event handling**. Button-click actions, `setOnAction()`, anonymous class and lambda handlers, updating a label. | Lab 8 |
| 134 | **Simple validation**. Empty and numeric input, invalid values, clear messages, one small interactive form. | Lab 8, CO4 |

## 13-database-jdbc

The course makes database connectivity optional under CO4. This folder teaches the requested minimum.

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 135 | **Database and SQL basics**. Table, row, column, primary key, a simple table, `INSERT`, `SELECT`, `UPDATE`, `DELETE`. | 📘 Basic SQL is needed to understand JDBC CRUD. |
| 136 | **JDBC connection**. Java 25-compatible driver and setup, URL, `DriverManager`, `Connection`, close, basic `SQLException` handling. | CO4 optional |
| 137 | **PreparedStatement**. Create, bind `?` parameters, execute a query or update, close. | CO4 optional |
| 138 | **ResultSet**. Receive results, `next()`, read integer and text fields, display, close. | CO4 optional |
| 139 | **Basic CRUD**. Create, read, update and delete records. Check each result. | CO4 optional |

## 14-mini-project

Build a small, moderately complex **Student Record Management System** with JavaFX. It manages students, courses and enrollments. Use an interface, manage records in `ArrayList`s, and save and load them from text files. Use only previously taught techniques. Database connectivity and multithreading are optional and the main program runs without them.

| ID | Lesson and approved coverage | Source |
|---:|---|---|
| 140 | **Problem and requirements**. Real-life need, objective, small feature set, JDK 25 and OpenJFX 25, expected results. | MP, CO4 |
| 141 | **Class design**. Classes, fields, methods, responsibilities, associations (students and courses), the interface, one simple class diagram in the PDF. | MP, CO4 |
| 142 | **Student and course models**. Student ID, name, marks; course code and title; constructors, private fields, getters, setters and basic validation. | MP, CO4 |
| 143 | **Record collections**. Store students and courses in `ArrayList`s, enroll a student in a course, find by ID, traverse, detect duplicates. | MP, CO4 |
| 144 | **Record operations and text storage**. Add, view, update, delete, check whether records exist, save and load records and enrollments with taught file I/O. | MP, CO4 |
| 145 | **JavaFX interface**. Window, layout, labels, text fields, buttons, actions and results. | MP, CO4 |
| 146 | **Validation and exception handling**. Missing values and records, invalid IDs, numeric input and mark range, clear error messages and file I/O errors. | MP, CO4 |
| 147 | **Integration and testing**. Connect model, interface, and storage. Test successful operations, save/load, invalid inputs and boundaries. Correct defects and demonstrate the application. | MP, CO4 |

## Labs, outcomes, and project deliverables

| ID | Requirement | Teaching topics |
|---:|---|---|
| 148 | Lab 1. Elementary Java and conditional statements | 003–017 |
| 149 | Lab 2. Loops, nested loops, arrays, methods and library functions | 018–032A |
| 150 | Lab 3. Design and implement simple classes, objects, and arrays of objects | 034–044, 051–052 |
| 151 | Lab 4. Implement class associations and inner classes | 056, 121–123A |
| 152 | Lab 5. Design and implement inheritance and polymorphism | 057–069 |
| 153 | Lab 6. Design and implement abstract classes and interfaces | 070–079 |
| 154 | Lab 7. Implement exceptions, file management, collections, and generics | 080–111 |
| 155 | Lab 8. Develop a GUI with JavaFX | 128–134 |
| 156 | CO1. Apply OOP fundamentals to solve problems | 001–056 |
| 157 | CO2. Develop reusable and modular code with inheritance, polymorphism, abstraction and interfaces | 057–079 |
| 158 | CO3. Build robust, data-driven programs with exceptions, generics, multithreading, inner classes and file I/O | 080–127 |
| 159 | CO4. Choose tools and design, build, test, demonstrate and report on an interactive GUI for a real-life problem. Threading and database connectivity are optional. | 112–120, 128–147, 160–161 |
| 160 | Write the mini project report, including design choices, tests and results. Put the material in the existing project PDF sections. | 140–147 |
| 161 | Demonstrate the project in an oral or poster presentation. Include guidance in the existing project PDF sections. | 140–147 |

For labs, use runnable exercises and matched solutions to support result analysis, discussion and post-lab reporting. Use practice and likely exam questions to prepare for the individual lab final.

| Assessment | Marks |
|---|---:|
| Class participation and viva | 5 |
| Class tests and quizzes | 15 |
| Midterm | 25 |
| Final | 30 |
| Lab performance | 10 |
| Individual lab final | 10 |
| Mini project demonstration | 5 |

## Scope limits and final audit

The approved exclusions are bitwise and shift operators, labeled break/continue, recursion, binary search, varargs, jagged arrays, garbage collection, object equality/hash-code lessons, nested exception handling, custom exceptions, deadlock, wait/notifyAll, method references, SQL joins and transactions. Call stack (086), `default`/`static` interface methods (079) and rethrowing with a cause (090) are mentioned only as far as those lessons state. Topic 006 explicitly uses String `equals()`. Keep packages and imports to a line where first used. Keep UML to the project class diagram, Collections to the basics and `ArrayList`, JavaFX to its listed controls and layouts plus Topic 116, and JDBC to Topics 135–139.

**Optional, only when asked, outside the phase folders:** `equals()`/`hashCode()`, recursion, binary search, custom exceptions, `StringBuilder`, `Iterator`, `Comparator`, `HashMap`.

**Ask the instructor:** page 11 lists Android Studio, but no lecture or lab covers Android.

After implementation, reread all 12 outline pages and audit the actual repository. Check the teaching subtopics under all 23 lectures, all eight lab groups, all four outcomes, and the project, report and presentation. Confirm approved prerequisites stay brief, and report which JavaFX/JDBC checks ran and what was blocked. Fix genuine coverage gaps within scope while preserving existing user work. Finish with a coverage table mapping requirements to actual files and verification.
