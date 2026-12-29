# CSE110 audit of phases 01–13

**141 lessons · 449 examples · 149 matched exercises · 167 programs run · 162 notes pages inspected.** All in-scope checks passed after corrections. CO4 is partial. Topics 140–147 and requirements 160–161 are deferred.

The review uses [AGENTS.md](AGENTS.md), the [checklist](CSE110-CHECKLIST.md) and all 12 pages of the EWU Summer 2026 outline `CSE_110_CourseOutline_Summer2026.pdf` from Downloads. The evidence below comes from the current files and new runs on this Mac.

## Folder results

The counts include both exercise files in each run total. Every row passed. No in-scope program was blocked. The last column records test boundaries.

| Folder | Lessons | Examples | Q pairs | PDF pages | Runs | Finding and action | Test limits |
|---|---:|---:|---:|---:|---:|---|---|
| [01-java-basics](01-java-basics) | 12 | 36 | 16 | 24 | 14 | 001 gave credits but left objectives and weekly contact hours implicit. Added the design and testing goal, 13-week split and lab comparison in source and notes p. 1. | macOS only |
| [02-control-flow](02-control-flow) | 9 | 27 | 10 | 18 | 11 | No gap found. The fall-through warning is deliberate in 017. | None |
| [03-methods-and-arrays](03-methods-and-arrays) | 12 | 48 | 14 | 12 | 14 | 030 detoured into parallel sorting. Replaced it with a traversal count. 032A used an excluded jagged grid. Made it rectangular and revised the notes on pp. 9 and 12. | None |
| [04-classes-and-objects](04-classes-and-objects) | 12 | 37 | 12 | 12 | 14 | Practice lacked an output comment. Appended the captured prompts and verified them on a second run. | None |
| [05-encapsulation-and-references](05-encapsulation-and-references) | 12 | 37 | 12 | 12 | 14 | Practice lacked an output comment. Appended the captured prompts and verified them on a second run. | None |
| [06-inheritance-and-polymorphism](06-inheritance-and-polymorphism) | 13 | 39 | 13 | 13 | 15 | Practice lacked an output comment. Appended the captured prompts and verified them on a second run. | None |
| [07-abstract-classes-and-interfaces](07-abstract-classes-and-interfaces) | 10 | 30 | 10 | 10 | 12 | Practice lacked an output comment. Appended the captured prompts and verified them on a second run. | None |
| [08-exceptions-and-file-io](08-exceptions-and-file-io) | 19 | 59 | 12 | 19 | 21 | Renumbered all 19 lessons and notes. Updated the captured 087 stack trace, including its source filename. | Temporary paths only |
| [09-generics-and-collections](09-generics-and-collections) | 13 | 44 | 13 | 13 | 15 | Renumbered all 13 lessons and notes, including shared box references and runtime class output. Restored the missing raw parameter and unchecked write in 106. Retained the safe wildcard and typed alternatives. | None |
| [10-multithreading](10-multithreading) | 9 | 28 | 9 | 9 | 11 | Renumbered all 9 lessons, notes and exercise references. Updated the VS Code launch target for 116. Only the three parcel lines in 117 varied in order. | Desktop run. VS Code UI untested |
| [11-nested-classes-and-lambda](11-nested-classes-and-lambda) | 8 | 26 | 10 | 8 | 10 | Renumbered all 8 lessons and notes. Static nested classes precede local and anonymous classes. ID 123A uses `LocalAndAnonymousClasses.java`. | None |
| [12-javafx](12-javafx) | 7 | 21 | 8 | 7 | 9 | Renumbered all 7 lessons, notes, setup commands and cross-references. Tested visible controls, clicks and form validation. | Automated desktop interactions |
| [13-database-jdbc](13-database-jdbc) | 5 | 17 | 10 | 5 | 7 | Renumbered all 5 lessons, notes and run commands. Verified SQL changes, read-back and failure paths in H2. | H2 in memory only |

## Verification and boundaries

- **Build.** Both `java -version` and `javac -version` reported 25.0.5.1. I compiled each folder separately with the installed JDK, UTF-8 and `-Xlint:all`. I checked class file version 69 and launched each entry point in its own JVM. Classes, scratch files, the JavaFX probe, the JDBC driver and test logs stayed outside the repository. I reran affected lessons after source fixes.
- **Source and outputs.** Each topic has one matching public class, a run header, three or four distinct examples with output and a common mistakes section. The 449 output blocks include GUI observations. I compared runs with the comments in source order. The four question printers in 04–07 initially had no output comments. I checked their prompts against the source strings and solution headings, appended the captured output, then recompiled and reran them against those comments. Of 167 runs, 166 matched exactly under these checks. In 117 the program packed Pen, Book, Bag while the comment records Pen, Bag, Book. Both runs have the same three jobs between the same fixed lines. No other variation was accepted.
- **Inputs and diagnostics.** I used the sample age, cost, course and name in 011, the marks 70, 80, 90 in 012, the two ticket responses 1 and 0 in 019 and the complete sample in phase 01 Solutions. Its second Q12 test with three zeros gave 0.00. The four lint warnings were intentional. The switch in 017 falls through once. The two raw declarations and one unchecked call in 106 explain the caught read failure. Commented compile errors were reviewed as teaching text.
- **Notes.** I opened and rendered all 162 pages, checked text bounds, inspected page layouts and compared each lesson’s selected output with its source. Every lesson has the seven required sections in order, with two pages per lesson in 01–02 and one elsewhere. Regenerated pages were checked for text changes, layout and class references. The 64 changed pages are 01 p. 1, 03 pp. 9 and 12, and all 61 pages in 08–13. The global IDs remain in the headings. Filenames match the public classes, including `TwoDimensionalArrays.java` for 032A and `LocalAndAnonymousClasses.java` for 123A.
- **OpenJFX.** I ran the macOS base, graphics and controls modules at 25.0.5.1 with native graphics access. In 116 the worker reported false for the UI-thread check, the posted update reported true and the result was 36. The desktop test used `--test` to close after the update. The [VS Code configuration](.vscode/launch.json) targets the renamed main class. I tested the class from the terminal. I did not launch VS Code.
- **Lab 8.** I opened all seven application windows and the Solutions window and ran the console Practice list. A JavaFX probe read visible control text, edited fields and fired real button handlers. It checked the window title, scene, layout gaps, read and clear actions, both handler styles and repeated edits. The seat form covered blank names and counts, spaces, text, a decimal, overflow, negative and zero counts, bounds 1 and 4, 5 and a valid 2. The copy form covered blank, invalid, 0, 1, 20 and 21, and three copies cost 6 taka. This was automated desktop testing on macOS.
- **JDBC.** I ran the in-memory H2 2.3.232 driver on the runtime classpath. The tests exercised table creation, inserts, ordered reads, parameter reuse, updates, deletes, read-back, empty results, closure and a bad URL. Additional checks rejected duplicate ID 1 with SQL state 23505, retained D'Costa, reported missing ID 8 on read, update and delete, and caught the missing-driver error with the JAR omitted. No external server or persistence test was required.
- **Scope.** The prerequisites support text comparison, numeric assignments, rectangular tables, wrapper types and basic SQL. Early syntax is introduced where used. The outline names JDK 1.8 on p. 11. The checklist selects JDK 25 and OpenJFX 25. Android Studio appears in the tools list without a corresponding lecture or lab. Pages 11–12 also cover grading, attendance, exams and conduct. These administrative items add no programming lesson.

## Lecture cross-check

The outline starts the lecture sequence on p. 2. The lesson IDs below lead to the file and method tables in this report. The page numbers in this table refer to the outline.

| Lecture | Pages | Subtopics checked | Teaching IDs | Status |
|---|---|---|---|---|
| L1 | 1–2 | Objectives, course structure, target language, tools, program form, values and expressions | 001–007, 009–012 | Pass |
| L2 | 2–3 | OOP principles, conditions, loops, methods and arrays | 008, 013–025, 027–033 including 032A | Pass |
| L3 | 3 | Model objects, define classes, instantiate with constructors, declare reference variables, use dot access for fields and methods | 034–041 | Pass |
| L4 | 3–4 | Field defaults, primitive and reference values, static and instance members, maintainable private state, getters and setters | 042–048 | Pass |
| L5 | 4 | Primitive and object arguments, arrays of objects, immutability, class scope and this | 049–055 | Pass |
| L6 | 4 | Subclasses, parent constructors and methods with super, overriding and its distinction from overloading | 026, 057–061 | Pass |
| L7 | 5 | Object.toString(), polymorphic calls, dynamic binding, casting and explicit narrowing | 062–066 | Pass |
| L8 | 5 | Protected fields and methods, preventing extension and overriding with final | 067–069 | Pass |
| L9 | 5 | Design and use abstract classes and methods | 070–072 | Pass |
| L10 | 5 | Common behavior, interface declarations, implementing classes and references | 073–075 | Pass |
| L11 | 5–6 | Natural order, Comparable, Cloneable and comparing the three type designs | 076–079 | Pass |
| L12 | 6 | Exceptions and benefits, Error, checked and unchecked types, declarations, throwing and catching | 080–085 | Pass |
| L13 | 6 | Propagation, diagnostics, finally, ordinary validation, unexpected failures and chaining | 086–090 | Pass |
| L14 | 6–7 | File and directory properties, creation, renaming, deletion, PrintWriter, automatic closure, Scanner and text replacement | 091–098 | Pass |
| L15 | 7 | Benefits of generics and using and declaring generic classes and interfaces | 099–103 | Pass |
| L16 | 7 | Reliability, readability, generic methods, bounds and legacy raw types | 100, 104–106 | Pass |
| L17 | 8 | Wildcards, erasure and generic restrictions | 107–109 | Pass |
| L18 | 8 | Concurrency, Runnable task classes and Thread creation | 112–114 | Pass |
| L19 | 8 | Thread controls, application thread and thread pools | 115–117 | Pass |
| L20 | 8 | Races, synchronized methods and blocks, explicit locks | 118–120 | Pass |
| L21 | 8 | Enclosing, inner and static nested classes, plus local and anonymous examples | 121–123A | Pass |
| L22 | 8 | Inner and static nested examples, shadowing and qualified access | 122–124 including 123A | Pass |
| L23 | 9 | Functional interfaces, lambda expressions and applications | 125–127 | Pass |

## Labs and outcomes

Pages 9–10 assign labs to CO4. The evidence shows available exercises and executed solutions. Classroom discussion, individual lab exams and student reports are outside this audit. For result analysis, compare the prediction, input, observed output and explanation of any difference. The exam questions in each topic support the individual lab final.

| ID | Requirement | Evidence from the runs | Status |
|---|---|---|---|
| 148 | Lab 1 · Elementary programming and conditions | 003–017. Phase 01 Q3–16 and 02 Q1–5 cover I/O, calculations, branches and switch. | Pass |
| 149 | Lab 2 · Loops, arrays, methods and libraries | 018–032A. Phase 02 Q6–10 and 03 Q1–14 include patterns, a missing search key, empty arrays, copying and table totals. | Pass |
| 150 | Lab 3 · Simple objects and object arrays | 034–044, 051–052. Phase 04 Q2–12 and 05 Q7–8 exercise construction, independent state, null slots, search and totals. | Pass |
| 151 | Lab 4 · Associations and inner classes | 056, 121–123A. Phase 05 Q12 shares a student across courses with separate registers. Phase 11 Q1–5 and Q10 use enclosing instances and nested types. | Pass |
| 152 | Lab 5 · Inheritance and polymorphism | 057–069. Phase 06 Q1–13 cover reuse, dynamic selection, guarded casts and access. | Pass |
| 153 | Lab 6 · Abstract classes and interfaces | 070–079. Phase 07 Q1–10 include delivery fees, interface roles, sorting, copying and payroll. | Pass |
| 154 | Lab 7 · Exceptions, files, collections and generics | 080–111. Phase 08 Q1–12 includes a verified text copy and marks totaling 225. Phase 09 Q1–13 ends with one remaining loan after replacement and removal. | Pass |
| 155 | Lab 8 · JavaFX GUI | 128–134. Phase 12 Q1–8 builds the copy desk with interactive cost validation. The desktop checks above exercised each part. | Pass |
| 156 | CO1 · Apply OOP fundamentals | 001–056. The work moves from problem inputs to objects, protected state, associations and arrays. Phase 05 Q8–12 combines these skills. | Pass |
| 157 | CO2 · Reusable, modular code | 057–079. Phase 06 Q7–8 and phase 07 Q6–10 use common reference types, dispatch, abstract behavior and contracts. | Pass |
| 158 | CO3 · Robust data-driven programs | 080–127 including 123A. File checks, typed lists, concurrent updates and nested classes appear in phases 08–11. Phase 10 Q7–9 contrasts the lost total 12 with the protected total 14 and checks stock left at 2. | Pass |
| 159 | CO4 · Tool selection, design, implementation and testing | Phase 10 covers worker and UI coordination, phase 12 builds and tests interactive forms, and phase 13 tests optional database connectivity. The integrated project, report and presentation remain deferred. | Partial |
| 140–147 | Project requirements, design, models, collections, storage, GUI, validation and integration | Phase 14 was excluded. No project folder was created or changed. | Deferred |
| 160 | Project report with design decisions, tests and results | Reserved for phase 14. | Deferred |
| 161 | Oral or poster presentation | Reserved for phase 14. | Deferred |

## Lesson evidence

Each row groups points checked at the same location. **Pass** means the indicated method or section covers those points after the corrections listed above. The example number refers to the adjacent output block. Linked lines identify the method to follow, including any helper or class it uses. For examples built in `main`, the links identify the called methods. JavaFX uses `launch` and `start` to reach its window examples. Q numbers refer to the linked pair of exercise files for that folder.

## 01-java-basics

Java tools, values, expressions, console I/O and elementary calculations. [Practice.java](01-java-basics/Practice.java) and [Solutions.java](01-java-basics/Solutions.java) match from Q1 to Q16. [01-java-basics-notes.pdf](01-java-basics/01-java-basics-notes.pdf) covers all 12 lessons.

### 001 · Course overview and programming fundamentals

[CourseAndProgramming.java](01-java-basics/CourseAndProgramming.java) · 3 examples with output · Q1 · [Notes pp. 1–2](01-java-basics/01-java-basics-notes.pdf#page=1)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 001 | Course objective, theory and lab credits, weekly hours and duration | [Notes PDF](01-java-basics/01-java-basics-notes.pdf#page=1) | Key rules, p. 1 | Fixed, pass |
| 001 | Programming as ordered instructions | [Notes PDF](01-java-basics/01-java-basics-notes.pdf#page=1) | Definition, p. 1 | Pass |
| 001 | Input, processing and output in sequence | `CourseAndProgramming.java` | 1 · [`showSteps()` L37](01-java-basics/CourseAndProgramming.java#L37) | Pass |
| 001 | Identify the inputs, calculation and result for the pen bill | `CourseAndProgramming.java` | 2 · [`showPenBill()` L45](01-java-basics/CourseAndProgramming.java#L45) | Pass |
| 001 | Identify the question and ignore the room number | `CourseAndProgramming.java` | 3 · [`findMissingSeats()` L57](01-java-basics/CourseAndProgramming.java#L57) | Pass |

### 002 · Java and development tools

[JavaAndTools.java](01-java-basics/JavaAndTools.java) · 3 examples with output · Q2 · [Notes pp. 3–4](01-java-basics/01-java-basics-notes.pdf#page=3)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 002 | Java and development tools | [Notes PDF](01-java-basics/01-java-basics-notes.pdf#page=3) | Definition, p. 3 | Pass |
| 002 | JDK, JRE and JVM roles, platform independence, installing JDK 25, PATH, terminal or IDE, both version commands | [Notes PDF](01-java-basics/01-java-basics-notes.pdf#page=3) | Key rules, p. 3 | Pass |
| 002 | Compile source to bytecode for the JVM | `JavaAndTools.java` | 1 · [`showBuildSteps()` L45](01-java-basics/JavaAndTools.java#L45) | Pass |
| 002 | Editor, compiler and runtime workflow | `JavaAndTools.java` | 2 · [`describeLabWorkflow()` L53](01-java-basics/JavaAndTools.java#L53) | Pass |
| 002 | Check the actual runtime version | `JavaAndTools.java` | 3 · [`checkRuntime()` L63](01-java-basics/JavaAndTools.java#L63) | Pass |

### 003 · First Java program

[FirstProgram.java](01-java-basics/FirstProgram.java) · 3 examples with output · Q3 · [Notes pp. 5–6](01-java-basics/01-java-basics-notes.pdf#page=5)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 003 | Source filename and class name, braces, comments, javac and java commands | [Notes PDF](01-java-basics/01-java-basics-notes.pdf#page=5) | Key rules, p. 5 | Pass |
| 003 | Class entry point main and method calls | `FirstProgram.java` | [`main()` L27](01-java-basics/FirstProgram.java#L27) | Pass |
| 003 | Print a statement terminated by a semicolon | `FirstProgram.java` | 1 · [`printGreeting()` L35](01-java-basics/FirstProgram.java#L35) | Pass |
| 003 | Execute statements in order | `FirstProgram.java` | 2 · [`printCampusNotice()` L43](01-java-basics/FirstProgram.java#L43) | Pass |
| 003 | Recognize and correct a compile error | `FirstProgram.java` | 3 · [`fixMissingSemicolon()` L53](01-java-basics/FirstProgram.java#L53) | Pass |

### 004 · Identifiers, variables, and constants

[VariablesAndConstants.java](01-java-basics/VariablesAndConstants.java) · 3 examples with output · Q4 · [Notes pp. 7–8](01-java-basics/01-java-basics-notes.pdf#page=7)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 004 | Identifier rules and reserved keywords | [Notes PDF](01-java-basics/01-java-basics-notes.pdf#page=7) | Key rules, p. 7 | Pass |
| 004 | Declare, assign the initial value, then reassign age | `VariablesAndConstants.java` | 1 · [`updateAge()` L32](01-java-basics/VariablesAndConstants.java#L32) | Pass |
| 004 | Initialize a final constant and a variable | `VariablesAndConstants.java` | 2 · [`showCapacity()` L45](01-java-basics/VariablesAndConstants.java#L45) | Pass |
| 004 | Distinguish case-sensitive names | `VariablesAndConstants.java` | 3 · [`trackCaseSensitiveNames()` L57](01-java-basics/VariablesAndConstants.java#L57) | Pass |

### 005 · Primitive types and literals

[PrimitiveTypes.java](01-java-basics/PrimitiveTypes.java) · 3 examples with output · Q5 · [Notes pp. 9–10](01-java-basics/01-java-basics-notes.pdf#page=9)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 005 | Widths and ranges of all eight types, including the boolean storage caveat | [Notes PDF](01-java-basics/01-java-basics-notes.pdf#page=9) | Key rules, p. 9 | Pass |
| 005 | byte, short, int, long, float, double, char and boolean values, L and f suffixes, character and boolean literals | `PrimitiveTypes.java` | 1 · [`showPrimitiveValues()` L36](01-java-basics/PrimitiveTypes.java#L36) | Pass |
| 005 | Choose types for age, mark and attendance | `PrimitiveTypes.java` | 2 · [`showStudentRecord()` L66](01-java-basics/PrimitiveTypes.java#L66) | Pass |
| 005 | Compare byte and short at 127 and 128 | `PrimitiveTypes.java` | 3 · [`chooseStockType()` L81](01-java-basics/PrimitiveTypes.java#L81) | Pass |

### 006 · Basic strings and text comparison

[Strings.java](01-java-basics/Strings.java) · 3 examples with output · Q6 · [Notes pp. 11–12](01-java-basics/01-java-basics-notes.pdf#page=11)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 006 | Declare String and char literals, concatenate and escape text | `Strings.java` | 1 · [`joinText()` L37](01-java-basics/Strings.java#L37) | Pass |
| 006 | Compare content with equals() and show why == fails for distinct objects with matching text | `Strings.java` | 2 · [`compareNames()` L56](01-java-basics/Strings.java#L56) | Pass |
| 006 | Distinguish empty text from a missing value | `Strings.java` | 3 · [`checkBlankAnswers()` L70](01-java-basics/Strings.java#L70) | Pass |

### 007 · Arithmetic and assignment operators

[Arithmetic.java](01-java-basics/Arithmetic.java) · 3 examples with output · Q7,14,16 · [Notes pp. 13–14](01-java-basics/01-java-basics-notes.pdf#page=13)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 007 | Arithmetic, integer and decimal division, remainder, compound assignments, increment, decrement, expression order and precedence | `Arithmetic.java` | 1 · [`showArithmetic()` L32](01-java-basics/Arithmetic.java#L32) | Pass |
| 007 | Update a bill with a compound assignment | `Arithmetic.java` | 2 · [`calculateBill()` L70](01-java-basics/Arithmetic.java#L70) | Pass |
| 007 | Check quotient and remainder for full boxes | `Arithmetic.java` | 3 · [`packFullBoxes()` L82](01-java-basics/Arithmetic.java#L82) | Pass |

### 008 · Relational and logical operators

[RelationalAndLogical.java](01-java-basics/RelationalAndLogical.java) · 3 examples with output · Q8 · [Notes pp. 15–16](01-java-basics/01-java-basics-notes.pdf#page=15)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 008 | Equality, inequality, ordering, AND, OR, NOT and short-circuit evaluation | `RelationalAndLogical.java` | 1 · [`compareValues()` L30](01-java-basics/RelationalAndLogical.java#L30) | Pass |
| 008 | Combine comparisons into a boolean expression | `RelationalAndLogical.java` | 2 · [`checkLabEntry()` L60](01-java-basics/RelationalAndLogical.java#L60) | Pass |
| 008 | Group alternatives and reject suspended users | `RelationalAndLogical.java` | 3 · [`checkLibraryAccess()` L71](01-java-basics/RelationalAndLogical.java#L71) | Pass |

### 009 · Basic type conversion

[TypeConversion.java](01-java-basics/TypeConversion.java) · 3 examples with output · Q9 · [Notes pp. 17–18](01-java-basics/01-java-basics-notes.pdf#page=17)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 009 | Compatible assignments and widening versus narrowing | [Notes PDF](01-java-basics/01-java-basics-notes.pdf#page=17) | Key rules, p. 17 | Pass |
| 009 | Automatic int to double, explicit casts and truncated fractions | `TypeConversion.java` | 1 · [`convertNumbers()` L31](01-java-basics/TypeConversion.java#L31) | Pass |
| 009 | Cast before dividing to keep the fraction | `TypeConversion.java` | 2 · [`shareWater()` L49](01-java-basics/TypeConversion.java#L49) | Pass |
| 009 | Show lost precision on long to float conversion | `TypeConversion.java` | 3 · [`showPrecisionLoss()` L60](01-java-basics/TypeConversion.java#L60) | Pass |

### 010 · Console output

[ConsoleOutput.java](01-java-basics/ConsoleOutput.java) · 3 examples with output · Q10 · [Notes pp. 19–20](01-java-basics/01-java-basics-notes.pdf#page=19)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 010 | Contrast print and println and use printf | `ConsoleOutput.java` | 1 · [`printLines()` L31](01-java-basics/ConsoleOutput.java#L31) | Pass |
| 010 | Format variables and a calculated receipt total | `ConsoleOutput.java` | 2 · [`printReceipt()` L44](01-java-basics/ConsoleOutput.java#L44) | Pass |
| 010 | Compare a rounded display with the original variable | `ConsoleOutput.java` | 3 · [`showRoundedDistance()` L63](01-java-basics/ConsoleOutput.java#L63) | Pass |

### 011 · Console input with Scanner

[ConsoleInput.java](01-java-basics/ConsoleInput.java) · 3 examples with output · Q11 · [Notes pp. 21–22](01-java-basics/01-java-basics-notes.pdf#page=21)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 011 | Scanner import and the unread line ending after token input | [Notes PDF](01-java-basics/01-java-basics-notes.pdf#page=21) | Key rules, p. 21 | Pass |
| 011 | Read a whole number and a decimal | `ConsoleInput.java` | 1 · [`readNumbers()` L39](01-java-basics/ConsoleInput.java#L39) | Pass |
| 011 | Read a word, consume the newline and read a complete name | `ConsoleInput.java` | 2 · [`readStudent()` L58](01-java-basics/ConsoleInput.java#L58) | Pass |
| 011 | Read the remainder of the same line | `ConsoleInput.java` | 3 · [`readSameLine()` L75](01-java-basics/ConsoleInput.java#L75) | Pass |

### 012 · Elementary programming problems

[ElementaryProblems.java](01-java-basics/ElementaryProblems.java) · 3 examples with output · Q12–14 · [Notes pp. 23–24](01-java-basics/01-java-basics-notes.pdf#page=23)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 012 | Identify inputs, select types, write the formula and check a sample by hand | [Notes PDF](01-java-basics/01-java-basics-notes.pdf#page=23) | Key rules, p. 23 | Pass |
| 012 | Multiply dimensions and display area with units | `ElementaryProblems.java` | 1 · [`findDeskArea()` L33](01-java-basics/ElementaryProblems.java#L33) | Pass |
| 012 | Average three input marks and check 80.00 | `ElementaryProblems.java` | 2 · [`averageMarks()` L48](01-java-basics/ElementaryProblems.java#L48) | Pass |
| 012 | Check 125 minutes as 2 hours and 5 minutes | `ElementaryProblems.java` | 3 · [`convertMinutes()` L65](01-java-basics/ElementaryProblems.java#L65) | Pass |

## 02-control-flow

Branches, conditional values, loops, control transfers and patterns. [Practice.java](02-control-flow/Practice.java) and [Solutions.java](02-control-flow/Solutions.java) match from Q1 to Q10. [02-control-flow-notes.pdf](02-control-flow/02-control-flow-notes.pdf) covers all 9 lessons.

### 013 · If

[IfStatement.java](02-control-flow/IfStatement.java) · 3 examples with output · Q1 · [Notes pp. 1–2](02-control-flow/02-control-flow-notes.pdf#page=1)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 013 | Test a boolean condition and run the true body | `IfStatement.java` | 1 · [`checkSign()` L28](02-control-flow/IfStatement.java#L28) | Pass |
| 013 | Skip the false body and continue | `IfStatement.java` | 2 · [`checkBook()` L39](02-control-flow/IfStatement.java#L39) | Pass |
| 013 | Apply a conditional discount at the boundary | `IfStatement.java` | 3 · [`applyDiscount()` L51](02-control-flow/IfStatement.java#L51) | Pass |

### 014 · If-else and the ternary operator

[IfElseAndTernary.java](02-control-flow/IfElseAndTernary.java) · 3 examples with output · Q2 · [Notes pp. 3–4](02-control-flow/02-control-flow-notes.pdf#page=3)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 014 | Select one value with condition ? valueIfTrue : valueIfFalse | [Notes PDF](02-control-flow/02-control-flow-notes.pdf#page=3) | Key rules, p. 3 | Pass |
| 014 | Run the false branch | `IfElseAndTernary.java` | 1 · [`classifyNumber()` L30](02-control-flow/IfElseAndTernary.java#L30) | Pass |
| 014 | Run the true branch and select text with a ternary | `IfElseAndTernary.java` | 2 · [`checkAge()` L43](02-control-flow/IfElseAndTernary.java#L43) | Pass |
| 014 | Select a numeric delivery fee | `IfElseAndTernary.java` | 3 · [`calculateDelivery()` L60](02-control-flow/IfElseAndTernary.java#L60) | Pass |

### 015 · Else-if ladder

[ElseIfLadder.java](02-control-flow/ElseIfLadder.java) · 3 examples with output · Q3 · [Notes pp. 5–6](02-control-flow/02-control-flow-notes.pdf#page=5)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 015 | Check multiple conditions in sequence | `ElseIfLadder.java` | 1 · [`classifyNumber()` L29](02-control-flow/ElseIfLadder.java#L29) | Pass |
| 015 | Evaluate thresholds in order and stop at the first match | `ElseIfLadder.java` | 2 · [`giveFeedback()` L44](02-control-flow/ElseIfLadder.java#L44) | Pass |
| 015 | Omit the optional final else and continue | `ElseIfLadder.java` | 3 · [`checkStock()` L59](02-control-flow/ElseIfLadder.java#L59) | Pass |

### 016 · Nested conditions

[NestedConditions.java](02-control-flow/NestedConditions.java) · 3 examples with output · Q4 · [Notes pp. 7–8](02-control-flow/02-control-flow-notes.pdf#page=7)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 016 | Indent inner statements and match else with the closest unmatched if | [Notes PDF](02-control-flow/02-control-flow-notes.pdf#page=7) | Key rules, p. 7 | Pass |
| 016 | Make a second decision depend on the first | `NestedConditions.java` | 1 · [`checkSingleDigit()` L27](02-control-flow/NestedConditions.java#L27) | Pass |
| 016 | Use braces to separate inner and outer alternatives | `NestedConditions.java` | 2 · [`checkBooking()` L40](02-control-flow/NestedConditions.java#L40) | Pass |
| 016 | Trace an outer else when the shop is closed | `NestedConditions.java` | 3 · [`checkDelivery()` L58](02-control-flow/NestedConditions.java#L58) | Pass |

### 017 · Switch

[SwitchStatement.java](02-control-flow/SwitchStatement.java) · 3 examples with output · Q5 · [Notes pp. 9–10](02-control-flow/02-control-flow-notes.pdf#page=9)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 017 | Match switch and case labels and exit with break | `SwitchStatement.java` | 1 · [`showChoice()` L34](02-control-flow/SwitchStatement.java#L34) | Pass |
| 017 | Demonstrate deliberate fall-through | `SwitchStatement.java` | 2 · [`showBenefits()` L52](02-control-flow/SwitchStatement.java#L52) | Pass |
| 017 | Group cases and handle a miss with default | `SwitchStatement.java` | 3 · [`assignDesk()` L71](02-control-flow/SwitchStatement.java#L71) | Pass |

### 018 · While

[WhileLoop.java](02-control-flow/WhileLoop.java) · 3 examples with output · Q6 · [Notes pp. 11–12](02-control-flow/02-control-flow-notes.pdf#page=11)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 018 | Missing counter update can cause an infinite loop | [Notes PDF](02-control-flow/02-control-flow-notes.pdf#page=12) | Common mistakes, p. 12 | Pass |
| 018 | Initialize, check the condition and update the counter | `WhileLoop.java` | 1 · [`countUp()` L30](02-control-flow/WhileLoop.java#L30) | Pass |
| 018 | Repeat while the upper limit allows | `WhileLoop.java` | 2 · [`printLabels()` L44](02-control-flow/WhileLoop.java#L44) | Pass |
| 018 | Observe zero iterations with an empty queue | `WhileLoop.java` | 3 · [`clearQueue()` L59](02-control-flow/WhileLoop.java#L59) | Pass |

### 019 · Do-while

[DoWhileLoop.java](02-control-flow/DoWhileLoop.java) · 3 examples with output · Q7 · [Notes pp. 13–14](02-control-flow/02-control-flow-notes.pdf#page=13)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 019 | Execute the body before checking the condition at least once | `DoWhileLoop.java` | 1 · [`checkOnce()` L32](02-control-flow/DoWhileLoop.java#L32) | Pass |
| 019 | Repeat input with 1 and stop with 0 | `DoWhileLoop.java` | 2 · [`requestTickets()` L47](02-control-flow/DoWhileLoop.java#L47) | Pass |
| 019 | Check a savings goal after each deposit | `DoWhileLoop.java` | 3 · [`countSavingsDays()` L67](02-control-flow/DoWhileLoop.java#L67) | Pass |

### 020 · For

[ForLoop.java](02-control-flow/ForLoop.java) · 3 examples with output · Q8–9 · [Notes pp. 15–16](02-control-flow/02-control-flow-notes.pdf#page=15)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 020 | Initialize, test and update an ascending counter and accumulator | `ForLoop.java` | 1 · [`sumNumbers()` L31](02-control-flow/ForLoop.java#L31) | Pass |
| 020 | Descend, skip with ordinary continue and exit with break | `ForLoop.java` | 2 · [`allocateSeats()` L43](02-control-flow/ForLoop.java#L43) | Pass |
| 020 | Use an exclusive upper boundary and a larger step | `ForLoop.java` | 3 · [`printDepartureTimes()` L61](02-control-flow/ForLoop.java#L61) | Pass |

### 021 · Nested loops

[NestedLoops.java](02-control-flow/NestedLoops.java) · 3 examples with output · Q10 · [Notes pp. 17–18](02-control-flow/02-control-flow-notes.pdf#page=17)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 021 | Restart the inner loop for each outer iteration | [Notes PDF](02-control-flow/02-control-flow-notes.pdf#page=17) | Key rules, p. 17 | Pass |
| 021 | Print a number pattern by row and column | `NestedLoops.java` | 1 · [`printNumberGrid()` L30](02-control-flow/NestedLoops.java#L30) | Pass |
| 021 | Print rows of seat characters | `NestedLoops.java` | 2 · [`showHall()` L44](02-control-flow/NestedLoops.java#L44) | Pass |
| 021 | Vary the inner boundary for a stepped character pattern | `NestedLoops.java` | 3 · [`printSteps()` L61](02-control-flow/NestedLoops.java#L61) | Pass |

## 03-methods-and-arrays

Method signatures, scope, overloads, library calls, arrays and 2D totals. [Practice.java](03-methods-and-arrays/Practice.java) and [Solutions.java](03-methods-and-arrays/Solutions.java) match from Q1 to Q14. [03-methods-and-arrays-notes.pdf](03-methods-and-arrays/03-methods-and-arrays-notes.pdf) covers all 12 lessons.

### 022 · Defining and calling methods

[DefiningAndCallingMethods.java](03-methods-and-arrays/DefiningAndCallingMethods.java) · 4 examples with output · Q1 · [Notes p. 1](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=1)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 022 | Method purpose, declaration, name, body and basic signature | [Notes PDF](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=1) | Key rules, p. 1 | Pass |
| 022 | Declare a method and call it twice | `DefiningAndCallingMethods.java` | 1 · [`drawLine()` L70](03-methods-and-arrays/DefiningAndCallingMethods.java#L70) | Pass |
| 022 | Resume in main after the call | `DefiningAndCallingMethods.java` | 2 · [`printHours()` L75](03-methods-and-arrays/DefiningAndCallingMethods.java#L75) | Pass |
| 022 | Reuse one method at multiple call sites | `DefiningAndCallingMethods.java` | 3 · [`printHeading()` L81](03-methods-and-arrays/DefiningAndCallingMethods.java#L81) | Pass |
| 022 | Follow a call to a second method | `DefiningAndCallingMethods.java` | 4 · [`openLab()` L87](03-methods-and-arrays/DefiningAndCallingMethods.java#L87) | Pass |

### 023 · Parameters and arguments

[ParametersAndArguments.java](03-methods-and-arrays/ParametersAndArguments.java) · 4 examples with output · Q2–3 · [Notes p. 2](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=2)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 023 | Formal parameters and actual arguments, order and compatible types | [Notes PDF](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=2) | Key rules, p. 2 | Pass |
| 023 | Supply one parameter | `ParametersAndArguments.java` | 1 · [`showDouble()` L65](03-methods-and-arrays/ParametersAndArguments.java#L65) | Pass |
| 023 | Supply multiple arguments of different types | `ParametersAndArguments.java` | 2 · [`printFare()` L70](03-methods-and-arrays/ParametersAndArguments.java#L70) | Pass |
| 023 | Observe positional argument order | `ParametersAndArguments.java` | 3 · [`showBalance()` L76](03-methods-and-arrays/ParametersAndArguments.java#L76) | Pass |
| 023 | Copy a primitive without changing the caller | `ParametersAndArguments.java` | 4 · [`previewBonus()` L82](03-methods-and-arrays/ParametersAndArguments.java#L82) | Pass |

### 024 · Void and value-returning methods

[VoidAndReturnValues.java](03-methods-and-arrays/VoidAndReturnValues.java) · 4 examples with output · Q1–2 · [Notes p. 3](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=3)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 024 | Return and store an int, then print a second result through a void method | `VoidAndReturnValues.java` | 1 · [`square()` L63](03-methods-and-arrays/VoidAndReturnValues.java#L63), [`printSquare()` L67](03-methods-and-arrays/VoidAndReturnValues.java#L67) | Pass |
| 024 | Use a returned subtotal in another expression | `VoidAndReturnValues.java` | 2 · [`subtotal()` L72](03-methods-and-arrays/VoidAndReturnValues.java#L72) | Pass |
| 024 | Use a boolean result in a condition | `VoidAndReturnValues.java` | 3 · [`passed()` L77](03-methods-and-arrays/VoidAndReturnValues.java#L77) | Pass |
| 024 | Use return to exit a void method early | `VoidAndReturnValues.java` | 4 · [`printPickup()` L82](03-methods-and-arrays/VoidAndReturnValues.java#L82) | Pass |

### 025 · Local variables and method scope

[LocalVariablesAndScope.java](03-methods-and-arrays/LocalVariablesAndScope.java) · 4 examples with output · Q3 · [Notes p. 4](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=4)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 025 | Separate method locals with the same name | `LocalVariablesAndScope.java` | 1 · [`showTotal()` L61](03-methods-and-arrays/LocalVariablesAndScope.java#L61) | Pass |
| 025 | Distinguish parameter and local scope | `LocalVariablesAndScope.java` | 2 · [`printDue()` L67](03-methods-and-arrays/LocalVariablesAndScope.java#L67) | Pass |
| 025 | Trace loop and block scope | `LocalVariablesAndScope.java` | 3 · [`trackWeeks()` L79](03-methods-and-arrays/LocalVariablesAndScope.java#L79) | Pass |
| 025 | Reuse names in disjoint branches | `LocalVariablesAndScope.java` | 4 · [`printDelivery()` L92](03-methods-and-arrays/LocalVariablesAndScope.java#L92) | Pass |

### 026 · Method overloading

[MethodOverloading.java](03-methods-and-arrays/MethodOverloading.java) · 4 examples with output · Q4 · [Notes p. 5](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=5)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 026 | Return type alone cannot distinguish overloads | [Notes PDF](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=5) | Key rules, p. 5 | Pass |
| 026 | Same name, different parameter counts | `MethodOverloading.java` | 1 · [`add()` L60](03-methods-and-arrays/MethodOverloading.java#L60), [`add()` L64](03-methods-and-arrays/MethodOverloading.java#L64) | Pass |
| 026 | Same name, different parameter types | `MethodOverloading.java` | 2 · [`cost()` L69](03-methods-and-arrays/MethodOverloading.java#L69), [`cost()` L73](03-methods-and-arrays/MethodOverloading.java#L73) | Pass |
| 026 | Change the order of unlike types | `MethodOverloading.java` | 3 · [`printDesk()` L78](03-methods-and-arrays/MethodOverloading.java#L78), [`printDesk()` L82](03-methods-and-arrays/MethodOverloading.java#L82) | Pass |
| 026 | Delegate from a shorter overload | `MethodOverloading.java` | 4 · [`invoice()` L87](03-methods-and-arrays/MethodOverloading.java#L87), [`invoice()` L91](03-methods-and-arrays/MethodOverloading.java#L91) | Pass |

### 027 · Java library methods

[JavaLibraryMethods.java](03-methods-and-arrays/JavaLibraryMethods.java) · 4 examples with output · Q5–6 · [Notes p. 6](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=6)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 027 | Call Math.sqrt, Math.pow and Math.abs | `JavaLibraryMethods.java` | 1 · [`computePowers()` L27](03-methods-and-arrays/JavaLibraryMethods.java#L27) | Pass |
| 027 | Call Math.min and Math.max to compare prices | `JavaLibraryMethods.java` | 2 · [`comparePrices()` L42](03-methods-and-arrays/JavaLibraryMethods.java#L42) | Pass |
| 027 | Combine existing methods for a diagonal | `JavaLibraryMethods.java` | 3 · [`measureDiagonal()` L60](03-methods-and-arrays/JavaLibraryMethods.java#L60) | Pass |
| 027 | Call basic String methods for indexing, slicing and comparison | `JavaLibraryMethods.java` | 4 · [`readCourseCode()` L75](03-methods-and-arrays/JavaLibraryMethods.java#L75) | Pass |

### 028 · Creating and initializing arrays

[CreatingAndInitializingArrays.java](03-methods-and-arrays/CreatingAndInitializingArrays.java) · 4 examples with output · Q7 · [Notes p. 7](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=7)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 028 | Store a fixed number of like elements | [Notes PDF](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=7) | Definition, p. 7 | Pass |
| 028 | Declare and allocate an array, including length zero | `CreatingAndInitializingArrays.java` | 1 · [`allocateCounts()` L29](03-methods-and-arrays/CreatingAndInitializingArrays.java#L29) | Pass |
| 028 | Use an initializer at declaration or later assignment | `CreatingAndInitializingArrays.java` | 2 · [`recordQuizMarks()` L43](03-methods-and-arrays/CreatingAndInitializingArrays.java#L43) | Pass |
| 028 | Observe numeric, boolean and reference defaults | `CreatingAndInitializingArrays.java` | 3 · [`checkBookingDefaults()` L57](03-methods-and-arrays/CreatingAndInitializingArrays.java#L57) | Pass |
| 028 | Fill allocated stock slots | `CreatingAndInitializingArrays.java` | 4 · [`setStartingStock()` L73](03-methods-and-arrays/CreatingAndInitializingArrays.java#L73) | Pass |

### 029 · Array elements

[ArrayElements.java](03-methods-and-arrays/ArrayElements.java) · 4 examples with output · Q7 · [Notes p. 8](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=8)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 029 | Read zero-based endpoints using length | `ArrayElements.java` | 1 · [`readEndpoints()` L29](03-methods-and-arrays/ArrayElements.java#L29) | Pass |
| 029 | Update elements by index | `ArrayElements.java` | 2 · [`updateStock()` L46](03-methods-and-arrays/ArrayElements.java#L46) | Pass |
| 029 | Guard both boundaries against invalid indexes | `ArrayElements.java` | 3 · [`checkSeatIndexes()` L61](03-methods-and-arrays/ArrayElements.java#L61), [`showSeat()` L99](03-methods-and-arrays/ArrayElements.java#L99) | Pass |
| 029 | Compare shared and copied elements | `ArrayElements.java` | 4 · [`copySchedule()` L79](03-methods-and-arrays/ArrayElements.java#L79) | Pass |

### 030 · Traversing arrays

[TraversingArrays.java](03-methods-and-arrays/TraversingArrays.java) · 4 examples with output · Q8 · [Notes p. 9](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=9)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 030 | Read and display positions with an ordinary for loop | `TraversingArrays.java` | 1 · [`displayIndexes()` L29](03-methods-and-arrays/TraversingArrays.java#L29) | Pass |
| 030 | Visit and display elements with an enhanced for loop | `TraversingArrays.java` | 2 · [`readDeliveries()` L43](03-methods-and-arrays/TraversingArrays.java#L43) | Pass |
| 030 | Traverse in reverse using indexes | `TraversingArrays.java` | 3 · [`reverseRoute()` L57](03-methods-and-arrays/TraversingArrays.java#L57) | Pass |
| 030 | Display ranked times and count qualifying entries | `TraversingArrays.java` | 4 · [`rankTimes()` L72](03-methods-and-arrays/TraversingArrays.java#L72) | Fixed, pass |

### 031 · Processing array data and array library methods

[ProcessingArrayData.java](03-methods-and-arrays/ProcessingArrayData.java) · 4 examples with output · Q9–10,13 · [Notes p. 10](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=10)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 031 | Sum elements and calculate a decimal average | `ProcessingArrayData.java` | 1 · [`sumAndAverage()` L35](03-methods-and-arrays/ProcessingArrayData.java#L35) | Pass |
| 031 | Minimum and maximum, Arrays.copyOf, Arrays.sort, Arrays.toString and Arrays.equals | `ProcessingArrayData.java` | 2 · [`checkTemperatures()` L56](03-methods-and-arrays/ProcessingArrayData.java#L56) | Pass |
| 031 | Count matching marks, use Arrays.fill and System.arraycopy | `ProcessingArrayData.java` | 3 · [`countMarks()` L88](03-methods-and-arrays/ProcessingArrayData.java#L88) | Pass |
| 031 | Find a first match with a loop and detect a missing ticket | `ProcessingArrayData.java` | 4 · [`findTickets()` L117](03-methods-and-arrays/ProcessingArrayData.java#L117) | Pass |

### 032 · Arrays with methods

[ArraysWithMethods.java](03-methods-and-arrays/ArraysWithMethods.java) · 4 examples with output · Q11–13 · [Notes p. 11](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=11)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 032 | Pass an array and process its elements | `ArraysWithMethods.java` | 1 · [`sum()` L80](03-methods-and-arrays/ArraysWithMethods.java#L80) | Pass |
| 032 | Change elements through a method and compare local reassignment | `ArraysWithMethods.java` | 2 · [`restock()` L89](03-methods-and-arrays/ArraysWithMethods.java#L89), [`tryReplacement()` L95](03-methods-and-arrays/ArraysWithMethods.java#L95) | Pass |
| 032 | Return a larger array and preserve the original | `ArraysWithMethods.java` | 3 · [`addSlots()` L101](03-methods-and-arrays/ArraysWithMethods.java#L101) | Pass |
| 032 | Return a combined array | `ArraysWithMethods.java` | 4 · [`join()` L106](03-methods-and-arrays/ArraysWithMethods.java#L106) | Pass |

### 032A · Two-dimensional arrays

[TwoDimensionalArrays.java](03-methods-and-arrays/TwoDimensionalArrays.java) · 4 examples with output · Q14 · [Notes p. 12](03-methods-and-arrays/03-methods-and-arrays-notes.pdf#page=12)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 032A | Declare and create a 2D array, access a row and column and call Arrays.deepToString | `TwoDimensionalArrays.java` | 1 · [`markSeat()` L31](03-methods-and-arrays/TwoDimensionalArrays.java#L31) | Pass |
| 032A | Use a rectangular initializer and traverse with nested loops | `TwoDimensionalArrays.java` | 2 · [`printRows()` L45](03-methods-and-arrays/TwoDimensionalArrays.java#L45) | Fixed, pass |
| 032A | Pass a table to a method and sum each row | `TwoDimensionalArrays.java` | 3 · [`printStallTotals()` L62](03-methods-and-arrays/TwoDimensionalArrays.java#L62) | Pass |
| 032A | Sum each column with reversed loop nesting | `TwoDimensionalArrays.java` | 4 · [`printDailyTotals()` L78](03-methods-and-arrays/TwoDimensionalArrays.java#L78) | Pass |

## 04-classes-and-objects

Modeling, constructors, references, defaults and class members. [Practice.java](04-classes-and-objects/Practice.java) and [Solutions.java](04-classes-and-objects/Solutions.java) match from Q1 to Q12. [04-classes-and-objects-notes.pdf](04-classes-and-objects/04-classes-and-objects-notes.pdf) covers all 12 lessons.

### 033 · OOP principles

[OOPPrinciples.java](04-classes-and-objects/OOPPrinciples.java) · 4 examples with output · Q1 · [Notes p. 1](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=1)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 033 | Organize rider data and behavior in an object | `OOPPrinciples.java` | 1 · [`groupDataAndActions()` L19](04-classes-and-objects/OOPPrinciples.java#L19) | Pass |
| 033 | Encapsulation protects balance and abstraction hides payment steps | `OOPPrinciples.java` | 2 · [`protectTheBalance()` L30](04-classes-and-objects/OOPPrinciples.java#L30) | Pass |
| 033 | Inheritance reuses pass behavior | `OOPPrinciples.java` | 3 · [`reusePassBehavior()` L43](04-classes-and-objects/OOPPrinciples.java#L43) | Pass |
| 033 | Polymorphism selects the fare | `OOPPrinciples.java` | 4 · [`chargeDifferentFares()` L52](04-classes-and-objects/OOPPrinciples.java#L52) | Pass |

### 034 · Classes and objects

[ClassesAndObjects.java](04-classes-and-objects/ClassesAndObjects.java) · 3 examples with output · Q2 · [Notes p. 2](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=2)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 034 | Class, object, lamp state and switching behavior | `ClassesAndObjects.java` | 1 · [`switchOnLamp()` L18](04-classes-and-objects/ClassesAndObjects.java#L18) | Pass |
| 034 | Calculate remaining room capacity from state | `ClassesAndObjects.java` | 2 · [`checkCapacity()` L30](04-classes-and-objects/ClassesAndObjects.java#L30) | Pass |
| 034 | Model a real library book and a loan | `ClassesAndObjects.java` | 3 · [`borrowLibraryBook()` L40](04-classes-and-objects/ClassesAndObjects.java#L40) | Pass |

### 035 · Defining a class

[DefiningAClass.java](04-classes-and-objects/DefiningAClass.java) · 3 examples with output · Q3 · [Notes p. 3](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=3)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 035 | Class declaration, class name and data field | `DefiningAClass.java` | 1 · [`readAField()` L18](04-classes-and-objects/DefiningAClass.java#L18) | Pass |
| 035 | Declare a method using two fields | `DefiningAClass.java` | 2 · [`calculateArea()` L26](04-classes-and-objects/DefiningAClass.java#L26) | Pass |
| 035 | Use two methods on one order | `DefiningAClass.java` | 3 · [`updateAnOrder()` L34](04-classes-and-objects/DefiningAClass.java#L34) | Pass |

### 036 · Creating objects

[CreatingObjects.java](04-classes-and-objects/CreatingObjects.java) · 3 examples with output · Q4 · [Notes p. 4](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=4)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 036 | Create an instance with new | `CreatingObjects.java` | 1 · [`fillOneCup()` L18](04-classes-and-objects/CreatingObjects.java#L18) | Pass |
| 036 | Demonstrate independent state on multiple objects | `CreatingObjects.java` | 2 · [`trackSeparateScores()` L28](04-classes-and-objects/CreatingObjects.java#L28) | Pass |
| 036 | Allocate one object per visitor | `CreatingObjects.java` | 3 · [`issueTickets()` L40](04-classes-and-objects/CreatingObjects.java#L40) | Pass |

### 037 · Constructors

[Constructors.java](04-classes-and-objects/Constructors.java) · 3 examples with output · Q5 · [Notes p. 5](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=5)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 037 | Constructor purpose, matching class name, execution during new and default constructor rule | [Notes PDF](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=5) | Key rules, p. 5 | Pass |
| 037 | Use the compiler-provided default constructor | `Constructors.java` | 1 · [`useDefaultConstructor()` L18](04-classes-and-objects/Constructors.java#L18) | Pass |
| 037 | Write a no-argument constructor to initialize time | `Constructors.java` | 2 · [`setStartingValue()` L27](04-classes-and-objects/Constructors.java#L27) | Pass |
| 037 | Trace each constructor call as an order opens | `Constructors.java` | 3 · [`openTwoOrders()` L35](04-classes-and-objects/Constructors.java#L35) | Pass |

### 038 · Parameterized constructors

[ParameterizedConstructors.java](04-classes-and-objects/ParameterizedConstructors.java) · 3 examples with output · Q6 · [Notes p. 6](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=6)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 038 | Pass a starting value to a constructor | `ParameterizedConstructors.java` | 1 · [`chooseStartingScore()` L18](04-classes-and-objects/ParameterizedConstructors.java#L18) | Pass |
| 038 | Set multiple fields from ordered parameters | `ParameterizedConstructors.java` | 2 · [`labelAProduct()` L28](04-classes-and-objects/ParameterizedConstructors.java#L28) | Pass |
| 038 | Overload constructors for default and custom stays | `ParameterizedConstructors.java` | 3 · [`bookRooms()` L36](04-classes-and-objects/ParameterizedConstructors.java#L36) | Pass |

### 039 · Object reference variables

[ObjectReferenceVariables.java](04-classes-and-objects/ObjectReferenceVariables.java) · 3 examples with output · Q7 · [Notes p. 7](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=7)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 039 | Declare a variable of a reference type, assign it and reach a field | `ObjectReferenceVariables.java` | 1 · [`assignAReference()` L18](04-classes-and-objects/ObjectReferenceVariables.java#L18) | Pass |
| 039 | Access one object through two references | `ObjectReferenceVariables.java` | 2 · [`shareOneNote()` L27](04-classes-and-objects/ObjectReferenceVariables.java#L27) | Pass |
| 039 | Reassign a reference without editing the objects | `ObjectReferenceVariables.java` | 3 · [`changeSelectedRoute()` L37](04-classes-and-objects/ObjectReferenceVariables.java#L37) | Pass |

### 040 · Accessing object fields

[AccessingObjectFields.java](04-classes-and-objects/AccessingObjectFields.java) · 3 examples with output · Q8 · [Notes p. 8](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=8)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 040 | Read a field with the dot operator | `AccessingObjectFields.java` | 1 · [`readAField()` L18](04-classes-and-objects/AccessingObjectFields.java#L18) | Pass |
| 040 | Assign and update a field | `AccessingObjectFields.java` | 2 · [`changeAField()` L27](04-classes-and-objects/AccessingObjectFields.java#L27) | Pass |
| 040 | Transfer stock between two different objects | `AccessingObjectFields.java` | 3 · [`moveStock()` L40](04-classes-and-objects/AccessingObjectFields.java#L40) | Pass |

### 041 · Accessing object methods

[AccessingObjectMethods.java](04-classes-and-objects/AccessingObjectMethods.java) · 3 examples with output · Q9 · [Notes p. 9](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=9)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 041 | Declare and call a no-argument instance method through an object | `AccessingObjectMethods.java` | 1 · [`ringBell()` L18](04-classes-and-objects/AccessingObjectMethods.java#L18) | Pass |
| 041 | Pass score arguments | `AccessingObjectMethods.java` | 2 · [`recordPoints()` L26](04-classes-and-objects/AccessingObjectMethods.java#L26), [`score()` L56](04-classes-and-objects/AccessingObjectMethods.java#L56) | Pass |
| 041 | Use values returned by two objects | `AccessingObjectMethods.java` | 3 · [`compareFares()` L36](04-classes-and-objects/AccessingObjectMethods.java#L36), [`costFor()` L68](04-classes-and-objects/AccessingObjectMethods.java#L68) | Pass |

### 042 · Reference fields and defaults

[ReferenceFieldsAndDefaults.java](04-classes-and-objects/ReferenceFieldsAndDefaults.java) · 3 examples with output · Q10 · [Notes p. 10](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=10)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 042 | Primitive fields default to numeric zero, false and the zero character | `ReferenceFieldsAndDefaults.java` | 1 · [`showPrimitiveDefaults()` L18](04-classes-and-objects/ReferenceFieldsAndDefaults.java#L18) | Pass |
| 042 | Assign local variables before reading | `ReferenceFieldsAndDefaults.java` | 2 · [`initializeLocals()` L36](04-classes-and-objects/ReferenceFieldsAndDefaults.java#L36) | Pass |
| 042 | Observe a null reference field and assign an object | `ReferenceFieldsAndDefaults.java` | 3 · [`assignARoom()` L49](04-classes-and-objects/ReferenceFieldsAndDefaults.java#L49) | Pass |

### 043 · Instance and static variables

[InstanceAndStaticVariables.java](04-classes-and-objects/InstanceAndStaticVariables.java) · 3 examples with output · Q11 · [Notes p. 11](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=11)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 043 | Store a separate variable in each instance | `InstanceAndStaticVariables.java` | 1 · [`keepSeparateCounts()` L18](04-classes-and-objects/InstanceAndStaticVariables.java#L18) | Pass |
| 043 | Access a shared static counter through the class | `InstanceAndStaticVariables.java` | 2 · [`countRegistrations()` L28](04-classes-and-objects/InstanceAndStaticVariables.java#L28) | Pass |
| 043 | Change a shared price and observe both objects | `InstanceAndStaticVariables.java` | 3 · [`changeTicketPrice()` L41](04-classes-and-objects/InstanceAndStaticVariables.java#L41) | Pass |

### 044 · Instance and static methods

[InstanceAndStaticMethods.java](04-classes-and-objects/InstanceAndStaticMethods.java) · 3 examples with output · Q12 · [Notes p. 12](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=12)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 044 | Choose by dependence on object state and observe static access restrictions | [Notes PDF](04-classes-and-objects/04-classes-and-objects-notes.pdf#page=12) | Key rules, p. 12 | Pass |
| 044 | Call an instance method on a battery | `InstanceAndStaticMethods.java` | 1 · [`callInstanceMethod()` L18](04-classes-and-objects/InstanceAndStaticMethods.java#L18) | Pass |
| 044 | Call a static conversion by class name | `InstanceAndStaticMethods.java` | 2 · [`callStaticMethod()` L27](04-classes-and-objects/InstanceAndStaticMethods.java#L27) | Pass |
| 044 | Give a static rule an object to access instance data | `InstanceAndStaticMethods.java` | 3 · [`checkDelivery()` L35](04-classes-and-objects/InstanceAndStaticMethods.java#L35) | Pass |

## 05-encapsulation-and-references

Encapsulation, argument passing, object arrays, immutability and associations. [Practice.java](05-encapsulation-and-references/Practice.java) and [Solutions.java](05-encapsulation-and-references/Solutions.java) match from Q1 to Q12. [05-encapsulation-and-references-notes.pdf](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf) covers all 12 lessons.

### 045 · Private fields and encapsulation

[PrivateFieldsAndEncapsulation.java](05-encapsulation-and-references/PrivateFieldsAndEncapsulation.java) · 3 examples with output · Q1 · [Notes p. 1](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf#page=1)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 045 | Restrict field access and expose public operations | `PrivateFieldsAndEncapsulation.java` | 1 · [`openGate()` L18](05-encapsulation-and-references/PrivateFieldsAndEncapsulation.java#L18) | Pass |
| 045 | Protect seat counts with validation | `PrivateFieldsAndEncapsulation.java` | 2 · [`reserveSeats()` L29](05-encapsulation-and-references/PrivateFieldsAndEncapsulation.java#L29) | Pass |
| 045 | Improve maintainability by hiding time representation | `PrivateFieldsAndEncapsulation.java` | 3 · [`readTravelTime()` L39](05-encapsulation-and-references/PrivateFieldsAndEncapsulation.java#L39), [`totalMinutes()` L78](05-encapsulation-and-references/PrivateFieldsAndEncapsulation.java#L78) | Pass |

### 046 · Getters

[Getters.java](05-encapsulation-and-references/Getters.java) · 3 examples with output · Q2 · [Notes p. 2](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf#page=2)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 046 | Return private data with a get-prefixed method | `Getters.java` | 1 · [`readPrice()` L18](05-encapsulation-and-references/Getters.java#L18) | Pass |
| 046 | Use is-prefixed boolean access | `Getters.java` | 2 · [`checkLab()` L28](05-encapsulation-and-references/Getters.java#L28) | Pass |
| 046 | Control access by revealing only the last two digits | `Getters.java` | 3 · [`identifyCard()` L38](05-encapsulation-and-references/Getters.java#L38) | Pass |

### 047 · Setters

[Setters.java](05-encapsulation-and-references/Setters.java) · 3 examples with output · Q3 · [Notes p. 3](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf#page=3)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 047 | Set a private field from a parameter | `Setters.java` | 1 · [`changeLabel()` L18](05-encapsulation-and-references/Setters.java#L18) | Pass |
| 047 | Validate inclusive endpoints and reject bad values | `Setters.java` | 2 · [`testVolumeLimits()` L28](05-encapsulation-and-references/Setters.java#L28) | Pass |
| 047 | Enforce a capacity limit | `Setters.java` | 3 · [`limitRegistration()` L43](05-encapsulation-and-references/Setters.java#L43) | Pass |

### 048 · Primitive and reference variables

[PrimitiveAndReferenceVariables.java](05-encapsulation-and-references/PrimitiveAndReferenceVariables.java) · 3 examples with output · Q4 · [Notes p. 4](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf#page=4)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 048 | Copy a primitive value independently | `PrimitiveAndReferenceVariables.java` | 1 · [`copyNumber()` L18](05-encapsulation-and-references/PrimitiveAndReferenceVariables.java#L18) | Pass |
| 048 | Copy a reference and observe shared changes | `PrimitiveAndReferenceVariables.java` | 2 · [`shareCounter()` L28](05-encapsulation-and-references/PrimitiveAndReferenceVariables.java#L28) | Pass |
| 048 | Assign null without losing the other reference | `PrimitiveAndReferenceVariables.java` | 3 · [`clearSelection()` L38](05-encapsulation-and-references/PrimitiveAndReferenceVariables.java#L38) | Pass |

### 049 · Primitive and object arguments

[PrimitiveAndObjectArguments.java](05-encapsulation-and-references/PrimitiveAndObjectArguments.java) · 3 examples with output · Q5 · [Notes p. 5](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf#page=5)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 049 | Pass a primitive by value | `PrimitiveAndObjectArguments.java` | 1 · [`copyPrimitiveArgument()` L18](05-encapsulation-and-references/PrimitiveAndObjectArguments.java#L18), [`preview()` L52](05-encapsulation-and-references/PrimitiveAndObjectArguments.java#L52) | Pass |
| 049 | Pass an object reference by value | `PrimitiveAndObjectArguments.java` | 2 · [`copyReferenceArgument()` L29](05-encapsulation-and-references/PrimitiveAndObjectArguments.java#L29), [`readTag()` L63](05-encapsulation-and-references/PrimitiveAndObjectArguments.java#L63) | Pass |
| 049 | Compare a copied count with a shared cart | `PrimitiveAndObjectArguments.java` | 3 · [`passCountAndCart()` L41](05-encapsulation-and-references/PrimitiveAndObjectArguments.java#L41), [`addItem()` L71](05-encapsulation-and-references/PrimitiveAndObjectArguments.java#L71) | Pass |

### 050 · Changing objects inside methods

[ChangingObjectsInsideMethods.java](05-encapsulation-and-references/ChangingObjectsInsideMethods.java) · 3 examples with output · Q6 · [Notes p. 6](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf#page=6)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 050 | Modify the referenced object and observe it after return | `ChangingObjectsInsideMethods.java` | 1 · [`changeSharedObject()` L18](05-encapsulation-and-references/ChangingObjectsInsideMethods.java#L18), [`advance()` L51](05-encapsulation-and-references/ChangingObjectsInsideMethods.java#L51) | Pass |
| 050 | Reassign only the parameter | `ChangingObjectsInsideMethods.java` | 2 · [`replaceLocalReference()` L28](05-encapsulation-and-references/ChangingObjectsInsideMethods.java#L28), [`replace()` L59](05-encapsulation-and-references/ChangingObjectsInsideMethods.java#L59) | Pass |
| 050 | Compare the caller’s state before and after replacement | `ChangingObjectsInsideMethods.java` | 3 · [`reviseDelivery()` L38](05-encapsulation-and-references/ChangingObjectsInsideMethods.java#L38), [`revise()` L69](05-encapsulation-and-references/ChangingObjectsInsideMethods.java#L69) | Pass |

### 051 · Creating object arrays

[CreatingObjectArrays.java](05-encapsulation-and-references/CreatingObjectArrays.java) · 3 examples with output · Q7 · [Notes p. 7](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf#page=7)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 051 | Declare and allocate an array of initially null references | `CreatingObjectArrays.java` | 1 · [`inspectNewArray()` L18](05-encapsulation-and-references/CreatingObjectArrays.java#L18) | Pass |
| 051 | Create an object at one index | `CreatingObjectArrays.java` | 2 · [`fillOneSlot()` L31](05-encapsulation-and-references/CreatingObjectArrays.java#L31) | Pass |
| 051 | Create distinct student objects in a loop | `CreatingObjectArrays.java` | 3 · [`createStudentRecords()` L43](05-encapsulation-and-references/CreatingObjectArrays.java#L43) | Pass |

### 052 · Processing object arrays

[ProcessingObjectArrays.java](05-encapsulation-and-references/ProcessingObjectArrays.java) · 3 examples with output · Q8 · [Notes p. 8](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf#page=8)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 052 | Access and traverse elements and call their methods | `ProcessingObjectArrays.java` | 1 · [`visitPlayers()` L18](05-encapsulation-and-references/ProcessingObjectArrays.java#L18) | Pass |
| 052 | Search by field while skipping nulls | `ProcessingObjectArrays.java` | 2 · [`findProducts()` L29](05-encapsulation-and-references/ProcessingObjectArrays.java#L29), [`find()` L80](05-encapsulation-and-references/ProcessingObjectArrays.java#L80) | Pass |
| 052 | Calculate a sum and average from fields | `ProcessingObjectArrays.java` | 3 · [`summarizeResults()` L39](05-encapsulation-and-references/ProcessingObjectArrays.java#L39) | Pass |

### 053 · Immutable objects and classes

[ImmutableObjectsAndClasses.java](05-encapsulation-and-references/ImmutableObjectsAndClasses.java) · 3 examples with output · Q9 · [Notes p. 9](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf#page=9)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 053 | Change mutable state through an alias | `ImmutableObjectsAndClasses.java` | 1 · [`editMutableDraft()` L18](05-encapsulation-and-references/ImmutableObjectsAndClasses.java#L18) | Pass |
| 053 | Use private final state and return a new immutable grade | `ImmutableObjectsAndClasses.java` | 2 · [`reviseByReplacement()` L28](05-encapsulation-and-references/ImmutableObjectsAndClasses.java#L28) | Pass |
| 053 | Protect the stored array with defensive copies on input and output | `ImmutableObjectsAndClasses.java` | 3 · [`protectReport()` L40](05-encapsulation-and-references/ImmutableObjectsAndClasses.java#L40), [`getMarks()` L90](05-encapsulation-and-references/ImmutableObjectsAndClasses.java#L90) | Pass |

### 054 · Class variable scope

[ClassVariableScope.java](05-encapsulation-and-references/ClassVariableScope.java) · 3 examples with output · Q10 · [Notes p. 10](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf#page=10)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 054 | Reuse local names in separate scopes | `ClassVariableScope.java` | 1 · [`reuseLocalNames()` L18](05-encapsulation-and-references/ClassVariableScope.java#L18) | Pass |
| 054 | Distinguish parameter and instance scope | `ClassVariableScope.java` | 2 · [`compareParameterAndField()` L33](05-encapsulation-and-references/ClassVariableScope.java#L33) | Pass |
| 054 | Trace a parameter, local, instance field and static field with repeated names | `ClassVariableScope.java` | 3 · [`calculateInvoice()` L43](05-encapsulation-and-references/ClassVariableScope.java#L43), [`total()` L65](05-encapsulation-and-references/ClassVariableScope.java#L65) | Pass |

### 055 · The this keyword

[ThisKeyword.java](05-encapsulation-and-references/ThisKeyword.java) · 3 examples with output · Q11 · [Notes p. 11](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf#page=11)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 055 | Resolve a parameter and field name conflict with this | `ThisKeyword.java` | 1 · [`resolveNameConflict()` L18](05-encapsulation-and-references/ThisKeyword.java#L18), [`setName()` L52](05-encapsulation-and-references/ThisKeyword.java#L52) | Pass |
| 055 | Call a method on the current object | `ThisKeyword.java` | 2 · [`callCurrentMethod()` L27](05-encapsulation-and-references/ThisKeyword.java#L27), [`pairCost()` L72](05-encapsulation-and-references/ThisKeyword.java#L72) | Pass |
| 055 | Chain constructors on one object with this() | `ThisKeyword.java` | 3 · [`chainConstructors()` L37](05-encapsulation-and-references/ThisKeyword.java#L37) | Pass |

### 056 · Class associations

[ClassAssociations.java](05-encapsulation-and-references/ClassAssociations.java) · 4 examples with output · Q12 · [Notes p. 12](05-encapsulation-and-references/05-encapsulation-and-references-notes.pdf#page=12)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 056 | Model a one-to-one HAS-A reference with composition | `ClassAssociations.java` | 1 · [`pairWatchAndDial()` L19](05-encapsulation-and-references/ClassAssociations.java#L19) | Pass |
| 056 | Use an array for one-to-many aggregation | `ClassAssociations.java` | 2 · [`releasePlayer()` L28](05-encapsulation-and-references/ClassAssociations.java#L28) | Pass |
| 056 | Share student references across club arrays for many-to-many membership | `ClassAssociations.java` | 3 · [`shareClubMembers()` L41](05-encapsulation-and-references/ClassAssociations.java#L41) | Pass |
| 056 | Own order lines through one-to-many composition | `ClassAssociations.java` | 4 · [`totalOrderLines()` L57](05-encapsulation-and-references/ClassAssociations.java#L57) | Pass |

## 06-inheritance-and-polymorphism

Inheritance, dispatch, casting and visibility restrictions. [Practice.java](06-inheritance-and-polymorphism/Practice.java) and [Solutions.java](06-inheritance-and-polymorphism/Solutions.java) match from Q1 to Q13. [06-inheritance-and-polymorphism-notes.pdf](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf) covers all 13 lessons.

### 057 · Inheritance and subclasses

[InheritanceAndSubclasses.java](06-inheritance-and-polymorphism/InheritanceAndSubclasses.java) · 3 examples with output · Q1 · [Notes p. 1](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=1)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 057 | Superclass, subclass, extends and IS-A relationship | [Notes PDF](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=1) | Key rules, p. 1 | Pass |
| 057 | Read an inherited field | `InheritanceAndSubclasses.java` | 1 · [`readInheritedField()` L18](06-inheritance-and-polymorphism/InheritanceAndSubclasses.java#L18) | Pass |
| 057 | Call inherited methods | `InheritanceAndSubclasses.java` | 2 · [`useInheritedMethod()` L27](06-inheritance-and-polymorphism/InheritanceAndSubclasses.java#L27) | Pass |
| 057 | Combine inherited and subclass behavior | `InheritanceAndSubclasses.java` | 3 · [`printStudentBadge()` L36](06-inheritance-and-polymorphism/InheritanceAndSubclasses.java#L36) | Pass |

### 058 · Superclass constructors

[SuperclassConstructors.java](06-inheritance-and-polymorphism/SuperclassConstructors.java) · 3 examples with output · Q2 · [Notes p. 2](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=2)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 058 | Trace the implicit superclass constructor call | `SuperclassConstructors.java` | 1 · [`traceImplicitCall()` L18](06-inheritance-and-polymorphism/SuperclassConstructors.java#L18) | Pass |
| 058 | Trace explicit super() calls and execution order | `SuperclassConstructors.java` | 2 · [`traceExplicitCalls()` L26](06-inheritance-and-polymorphism/SuperclassConstructors.java#L26) | Pass |
| 058 | Pass arguments to the parent constructor | `SuperclassConstructors.java` | 3 · [`issuePass()` L35](06-inheritance-and-polymorphism/SuperclassConstructors.java#L35) | Pass |

### 059 · Superclass methods

[SuperclassMethods.java](06-inheritance-and-polymorphism/SuperclassMethods.java) · 3 examples with output · Q3 · [Notes p. 3](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=3)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 059 | Call an accessible inherited method directly and with super | `SuperclassMethods.java` | 1 · [`reuseGreeting()` L18](06-inheritance-and-polymorphism/SuperclassMethods.java#L18), [`welcome()` L50](06-inheritance-and-polymorphism/SuperclassMethods.java#L50) | Pass |
| 059 | Reuse a superclass update twice | `SuperclassMethods.java` | 2 · [`countPair()` L28](06-inheritance-and-polymorphism/SuperclassMethods.java#L28) | Pass |
| 059 | Build a fee on the parent subtotal | `SuperclassMethods.java` | 3 · [`quoteDelivery()` L37](06-inheritance-and-polymorphism/SuperclassMethods.java#L37) | Pass |

### 060 · Method overriding

[MethodOverriding.java](06-inheritance-and-polymorphism/MethodOverriding.java) · 3 examples with output · Q4 · [Notes p. 4](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=4)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 060 | Override an instance method with the matching signature and @Override | `MethodOverriding.java` | 1 · [`replaceSound()` L18](06-inheritance-and-polymorphism/MethodOverriding.java#L18) | Pass |
| 060 | Return a compatible, more specific type | `MethodOverriding.java` | 2 · [`returnSpecificCopy()` L27](06-inheritance-and-polymorphism/MethodOverriding.java#L27) | Pass |
| 060 | Widen visibility and reuse the original price | `MethodOverriding.java` | 3 · [`discountTickets()` L35](06-inheritance-and-polymorphism/MethodOverriding.java#L35) | Pass |

### 061 · Overloading and overriding

[OverloadingAndOverriding.java](06-inheritance-and-polymorphism/OverloadingAndOverriding.java) · 3 examples with output · Q5 · [Notes p. 5](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=5)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 061 | Overload by parameter count | `OverloadingAndOverriding.java` | 1 · [`chooseByCount()` L18](06-inheritance-and-polymorphism/OverloadingAndOverriding.java#L18) | Pass |
| 061 | Override one inherited signature | `OverloadingAndOverriding.java` | 2 · [`overrideOneSignature()` L28](06-inheritance-and-polymorphism/OverloadingAndOverriding.java#L28) | Pass |
| 061 | Select an overload at compile time and dispatch its override at runtime | `OverloadingAndOverriding.java` | 3 · [`routeMessages()` L38](06-inheritance-and-polymorphism/OverloadingAndOverriding.java#L38) | Pass |

### 062 · Object and toString()

[ObjectAndToString.java](06-inheritance-and-polymorphism/ObjectAndToString.java) · 3 examples with output · Q6 · [Notes p. 6](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=6)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 062 | Object as common superclass and inherited toString() behavior | `ObjectAndToString.java` | 1 · [`inspectDefaultText()` L18](06-inheritance-and-polymorphism/ObjectAndToString.java#L18) | Pass |
| 062 | Return useful point text | `ObjectAndToString.java` | 2 · [`describePoint()` L30](06-inheritance-and-polymorphism/ObjectAndToString.java#L30) | Pass |
| 062 | Display an object in a receipt | `ObjectAndToString.java` | 3 · [`printReceipt()` L39](06-inheritance-and-polymorphism/ObjectAndToString.java#L39) | Pass |

### 063 · Polymorphism

[Polymorphism.java](06-inheritance-and-polymorphism/Polymorphism.java) · 3 examples with output · Q7 · [Notes p. 7](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=7)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 063 | Assign different subclasses to a superclass reference | `Polymorphism.java` | 1 · [`changeInstrument()` L18](06-inheritance-and-polymorphism/Polymorphism.java#L18) | Pass |
| 063 | Pass subclass objects as polymorphic arguments | `Polymorphism.java` | 2 · [`sendReminders()` L29](06-inheritance-and-polymorphism/Polymorphism.java#L29) | Pass |
| 063 | Process mixed rides through a common type | `Polymorphism.java` | 3 · [`totalFares()` L38](06-inheritance-and-polymorphism/Polymorphism.java#L38) | Pass |

### 064 · Dynamic binding

[DynamicBinding.java](06-inheritance-and-polymorphism/DynamicBinding.java) · 3 examples with output · Q8 · [Notes p. 8](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=8)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 064 | Distinguish declared reference type and actual object type | `DynamicBinding.java` | 1 · [`compareFieldAndMethod()` L18](06-inheritance-and-polymorphism/DynamicBinding.java#L18) | Pass |
| 064 | Select the closest override at runtime | `DynamicBinding.java` | 2 · [`findClosestOverride()` L29](06-inheritance-and-polymorphism/DynamicBinding.java#L29) | Pass |
| 064 | Dispatch a call inside inherited code | `DynamicBinding.java` | 3 · [`calculateBalance()` L37](06-inheritance-and-polymorphism/DynamicBinding.java#L37) | Pass |

### 065 · Upcasting

[Upcasting.java](06-inheritance-and-polymorphism/Upcasting.java) · 3 examples with output · Q9 · [Notes p. 9](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=9)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 065 | Upcast automatically to a superclass reference | `Upcasting.java` | 1 · [`shareObject()` L18](06-inheritance-and-polymorphism/Upcasting.java#L18) | Pass |
| 065 | Identify available members from the declared type | `Upcasting.java` | 2 · [`checkAvailableMethods()` L30](06-inheritance-and-polymorphism/Upcasting.java#L30) | Pass |
| 065 | Return a subclass as a superclass | `Upcasting.java` | 3 · [`returnDelivery()` L42](06-inheritance-and-polymorphism/Upcasting.java#L42) | Pass |

### 066 · Downcasting

[Downcasting.java](06-inheritance-and-polymorphism/Downcasting.java) · 3 examples with output · Q10 · [Notes p. 10](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=10)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 066 | Why narrowing needs an explicit cast and when ClassCastException occurs | [Notes PDF](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=10) | Key rules, p. 10 | Pass |
| 066 | Recover a known subtype with a cast | `Downcasting.java` | 1 · [`recoverKnownType()` L18](06-inheritance-and-polymorphism/Downcasting.java#L18) | Pass |
| 066 | Identify an invalid cast before it runs | `Downcasting.java` | 2 · [`rejectWrongType()` L30](06-inheritance-and-polymorphism/Downcasting.java#L30) | Pass |
| 066 | Guard subtype-only calls with instanceof | `Downcasting.java` | 3 · [`printDownloads()` L41](06-inheritance-and-polymorphism/Downcasting.java#L41) | Pass |

### 067 · Protected visibility

[ProtectedVisibility.java](06-inheritance-and-polymorphism/ProtectedVisibility.java) · 3 examples with output · Q11 · [Notes p. 11](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=11)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 067 | Access a protected field from a subclass | `ProtectedVisibility.java` | 1 · [`readProtectedField()` L18](06-inheritance-and-polymorphism/ProtectedVisibility.java#L18), [`score()` L51](06-inheritance-and-polymorphism/ProtectedVisibility.java#L51) | Pass |
| 067 | Access protected members within the same package | `ProtectedVisibility.java` | 2 · [`usePackageAccess()` L26](06-inheritance-and-polymorphism/ProtectedVisibility.java#L26) | Pass |
| 067 | Call a protected superclass method from a subclass | `ProtectedVisibility.java` | 3 · [`applyLoyaltyBonus()` L36](06-inheritance-and-polymorphism/ProtectedVisibility.java#L36), [`reward()` L73](06-inheritance-and-polymorphism/ProtectedVisibility.java#L73) | Pass |

### 068 · Final classes

[FinalClasses.java](06-inheritance-and-polymorphism/FinalClasses.java) · 3 examples with output · Q12 · [Notes p. 12](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=12)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 068 | Use final to prevent subclassing while permitting construction | `FinalClasses.java` | 1 · [`createFinalObject()` L18](06-inheritance-and-polymorphism/FinalClasses.java#L18) | Pass |
| 068 | Allow inherited behavior and mutable state | `FinalClasses.java` | 2 · [`changeFinalClassState()` L26](06-inheritance-and-polymorphism/FinalClasses.java#L26) | Pass |
| 068 | Use a final type as a component | `FinalClasses.java` | 3 · [`calculateBill()` L36](06-inheritance-and-polymorphism/FinalClasses.java#L36) | Pass |

### 069 · Final methods

[FinalMethods.java](06-inheritance-and-polymorphism/FinalMethods.java) · 3 examples with output · Q13 · [Notes p. 13](06-inheritance-and-polymorphism/06-inheritance-and-polymorphism-notes.pdf#page=13)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 069 | Call an accessible inherited final method | `FinalMethods.java` | 1 · [`callInheritedMethod()` L18](06-inheritance-and-polymorphism/FinalMethods.java#L18), [`limit()` L48](06-inheritance-and-polymorphism/FinalMethods.java#L48) | Pass |
| 069 | Distinguish legal overloading from forbidden overriding | `FinalMethods.java` | 2 · [`overloadFinalMethod()` L26](06-inheritance-and-polymorphism/FinalMethods.java#L26) | Pass |
| 069 | Keep a formula final and override only the rate | `FinalMethods.java` | 3 · [`chargeForParking()` L36](06-inheritance-and-polymorphism/FinalMethods.java#L36) | Pass |

## 07-abstract-classes-and-interfaces

Abstraction, interfaces, natural order, copying and type choice. [Practice.java](07-abstract-classes-and-interfaces/Practice.java) and [Solutions.java](07-abstract-classes-and-interfaces/Solutions.java) match from Q1 to Q10. [07-abstract-classes-and-interfaces-notes.pdf](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf) covers all 10 lessons.

### 070 · Abstract classes

[AbstractClasses.java](07-abstract-classes-and-interfaces/AbstractClasses.java) · 3 examples with output · Q1 · [Notes p. 1](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf#page=1)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 070 | Abstract declaration, common abstraction and direct instantiation restriction | [Notes PDF](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf#page=1) | Key rules, p. 1 | Pass |
| 070 | Inherit a concrete method | `AbstractClasses.java` | 1 · [`useConcreteMethod()` L19](07-abstract-classes-and-interfaces/AbstractClasses.java#L19) | Pass |
| 070 | Initialize fields through an abstract class constructor | `AbstractClasses.java` | 2 · [`setRoomNumbers()` L28](07-abstract-classes-and-interfaces/AbstractClasses.java#L28) | Pass |
| 070 | Hide shared balance logic in the base class | `AbstractClasses.java` | 3 · [`spendMealCredit()` L39](07-abstract-classes-and-interfaces/AbstractClasses.java#L39) | Pass |

### 071 · Abstract methods

[AbstractMethods.java](07-abstract-classes-and-interfaces/AbstractMethods.java) · 3 examples with output · Q2 · [Notes p. 2](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf#page=2)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 071 | Declare a bodyless method and implement it | `AbstractMethods.java` | 1 · [`supplyABody()` L18](07-abstract-classes-and-interfaces/AbstractMethods.java#L18) | Pass |
| 071 | Require the concrete subclass to finish missing methods | `AbstractMethods.java` | 2 · [`passOnARequirement()` L26](07-abstract-classes-and-interfaces/AbstractMethods.java#L26) | Pass |
| 071 | Call an abstract operation from shared code | `AbstractMethods.java` | 3 · [`calculatePrintingBill()` L34](07-abstract-classes-and-interfaces/AbstractMethods.java#L34) | Pass |

### 072 · Using abstract classes

[UsingAbstractClasses.java](07-abstract-classes-and-interfaces/UsingAbstractClasses.java) · 3 examples with output · Q3 · [Notes p. 3](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf#page=3)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 072 | Extend an abstract class, implement its method and create a concrete object via an abstract reference | `UsingAbstractClasses.java` | 1 · [`useBaseReference()` L19](07-abstract-classes-and-interfaces/UsingAbstractClasses.java#L19) | Pass |
| 072 | Switch implementations through the same reference | `UsingAbstractClasses.java` | 2 · [`switchDeliveryMethod()` L28](07-abstract-classes-and-interfaces/UsingAbstractClasses.java#L28) | Pass |
| 072 | Process several concrete types in one loop | `UsingAbstractClasses.java` | 3 · [`totalTravelFares()` L39](07-abstract-classes-and-interfaces/UsingAbstractClasses.java#L39) | Pass |

### 073 · Defining interfaces

[DefiningInterfaces.java](07-abstract-classes-and-interfaces/DefiningInterfaces.java) · 3 examples with output · Q4 · [Notes p. 4](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf#page=4)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 073 | Declare an interface for shared behavior and an abstract signature | `DefiningInterfaces.java` | 1 · [`declareBehavior()` L19](07-abstract-classes-and-interfaces/DefiningInterfaces.java#L19) | Pass |
| 073 | Access an interface constant | `DefiningInterfaces.java` | 2 · [`readSharedLimit()` L27](07-abstract-classes-and-interfaces/DefiningInterfaces.java#L27) | Pass |
| 073 | Combine a parameterized method and a constant | `DefiningInterfaces.java` | 3 · [`checkLibraryLoan()` L35](07-abstract-classes-and-interfaces/DefiningInterfaces.java#L35) | Pass |

### 074 · Implementing interfaces

[ImplementingInterfaces.java](07-abstract-classes-and-interfaces/ImplementingInterfaces.java) · 3 examples with output · Q5 · [Notes p. 5](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf#page=5)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 074 | Use implements and provide the required public method | `ImplementingInterfaces.java` | 1 · [`providePublicMethod()` L19](07-abstract-classes-and-interfaces/ImplementingInterfaces.java#L19) | Pass |
| 074 | Implement all operations using object state | `ImplementingInterfaces.java` | 2 · [`implementBothOperations()` L27](07-abstract-classes-and-interfaces/ImplementingInterfaces.java#L27) | Pass |
| 074 | Implement two interfaces on one machine | `ImplementingInterfaces.java` | 3 · [`copyDocument()` L37](07-abstract-classes-and-interfaces/ImplementingInterfaces.java#L37) | Pass |

### 075 · Interface references

[InterfaceReferences.java](07-abstract-classes-and-interfaces/InterfaceReferences.java) · 3 examples with output · Q6 · [Notes p. 6](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf#page=6)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 075 | Declare an interface reference and assign an implementing object | `InterfaceReferences.java` | 1 · [`declareAndAssign()` L18](07-abstract-classes-and-interfaces/InterfaceReferences.java#L18) | Pass |
| 075 | Call the same method on different implementations | `InterfaceReferences.java` | 2 · [`changeDisplay()` L28](07-abstract-classes-and-interfaces/InterfaceReferences.java#L28) | Pass |
| 075 | Pass implementations through an interface parameter | `InterfaceReferences.java` | 3 · [`sendClassReminder()` L39](07-abstract-classes-and-interfaces/InterfaceReferences.java#L39) | Pass |

### 076 · Natural ordering with Comparable

[NaturalOrdering.java](07-abstract-classes-and-interfaces/NaturalOrdering.java) · 3 examples with output · Q7 · [Notes p. 7](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf#page=7)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 076 | Meaning of the Comparable type argument | [Notes PDF](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf#page=7) | Key rules, p. 7 | Pass |
| 076 | Observe natural String order | `NaturalOrdering.java` | 1 · [`useStringOrder()` L19](07-abstract-classes-and-interfaces/NaturalOrdering.java#L19) | Pass |
| 076 | Implement Comparable for a seat with numeric order | `NaturalOrdering.java` | 2 · [`compareSeatNumbers()` L29](07-abstract-classes-and-interfaces/NaturalOrdering.java#L29) | Pass |
| 076 | Choose departure time as the comparison field | `NaturalOrdering.java` | 3 · [`chooseEarlierFlight()` L38](07-abstract-classes-and-interfaces/NaturalOrdering.java#L38) | Pass |

### 077 · Implementing compareTo()

[ImplementingCompareTo.java](07-abstract-classes-and-interfaces/ImplementingCompareTo.java) · 3 examples with output · Q8 · [Notes p. 8](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf#page=8)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 077 | Check negative, zero and positive compareTo results | `ImplementingCompareTo.java` | 1 · [`readAllThreeSigns()` L22](07-abstract-classes-and-interfaces/ImplementingCompareTo.java#L22) | Pass |
| 077 | Detect a tie | `ImplementingCompareTo.java` | 2 · [`recognizeATie()` L35](07-abstract-classes-and-interfaces/ImplementingCompareTo.java#L35) | Pass |
| 077 | Order custom objects in an array with Arrays.sort | `ImplementingCompareTo.java` | 3 · [`sortRaceResults()` L46](07-abstract-classes-and-interfaces/ImplementingCompareTo.java#L46) | Pass |

### 078 · Cloneable

[CloneableDemo.java](07-abstract-classes-and-interfaces/CloneableDemo.java) · 3 examples with output · Q9 · [Notes p. 9](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf#page=9)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 078 | Explain throws CloneNotSupportedException | `CloneableDemo.java` | [`main()` L12](07-abstract-classes-and-interfaces/CloneableDemo.java#L12) | Pass |
| 078 | Use Cloneable and inherited super.clone() for a separate object | `CloneableDemo.java` | 1 · [`copyPrimitiveField()` L19](07-abstract-classes-and-interfaces/CloneableDemo.java#L19) | Pass |
| 078 | Observe shared mutable state after a shallow copy | `CloneableDemo.java` | 2 · [`observeSharedArray()` L31](07-abstract-classes-and-interfaces/CloneableDemo.java#L31) | Pass |
| 078 | Copy the referenced array before editing | `CloneableDemo.java` | 3 · [`protectOriginalMarks()` L43](07-abstract-classes-and-interfaces/CloneableDemo.java#L43) | Pass |

### 079 · Concrete classes, abstract classes, and interfaces

[ComparingTypes.java](07-abstract-classes-and-interfaces/ComparingTypes.java) · 3 examples with output · Q10 · [Notes p. 10](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf#page=10)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 079 | Compare instantiation, fields, constructors and method bodies, including default and static interface methods in Java 25 | [Notes PDF](07-abstract-classes-and-interfaces/07-abstract-classes-and-interfaces-notes.pdf#page=10) | Key rules, p. 10 | Pass |
| 079 | Construct a concrete class with implemented methods | `ComparingTypes.java` | 1 · [`createConcreteObject()` L18](07-abstract-classes-and-interfaces/ComparingTypes.java#L18) | Pass |
| 079 | Initialize abstract base state and supply an override | `ComparingTypes.java` | 2 · [`shareBaseState()` L26](07-abstract-classes-and-interfaces/ComparingTypes.java#L26) | Pass |
| 079 | Compare extends and implements in one concrete subclass | `ComparingTypes.java` | 3 · [`printStaffBadge()` L35](07-abstract-classes-and-interfaces/ComparingTypes.java#L35) | Pass |

## 08-exceptions-and-file-io

Exception handling, file operations, resource closure, scanning and replacement. [Practice.java](08-exceptions-and-file-io/Practice.java) and [Solutions.java](08-exceptions-and-file-io/Solutions.java) match from Q1 to Q12. [08-exceptions-and-file-io-notes.pdf](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf) covers all 19 lessons.

### 080 · Exception handling

[ExceptionHandling.java](08-exceptions-and-file-io/ExceptionHandling.java) · 3 examples with output · Q2–4 · [Notes p. 1](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=1)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 080 | Exception as an object that interrupts execution | [Notes PDF](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=1) | Definition, p. 1 | Pass |
| 080 | Observe the skipped statements and recovery | `ExceptionHandling.java` | 1 · [`interruptCalculation()` L16](08-exceptions-and-file-io/ExceptionHandling.java#L16) | Pass |
| 080 | Separate error handling from conversion | `ExceptionHandling.java` | 2 · [`readQuantity()` L34](08-exceptions-and-file-io/ExceptionHandling.java#L34) | Pass |
| 080 | Continue processing other orders after a failure | `ExceptionHandling.java` | 3 · [`priceOrders()` L47](08-exceptions-and-file-io/ExceptionHandling.java#L47) | Pass |

### 081 · Error and Exception

[ErrorAndException.java](08-exceptions-and-file-io/ErrorAndException.java) · 3 examples with output · Q1 · [Notes p. 2](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=2)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 081 | Show the Throwable hierarchy with Error and Exception | `ErrorAndException.java` | 1 · [`identifyBranches()` L16](08-exceptions-and-file-io/ErrorAndException.java#L16) | Pass |
| 081 | Inspect a serious OutOfMemoryError without exhausting memory | `ErrorAndException.java` | 2 · [`classifyMemoryFailure()` L27](08-exceptions-and-file-io/ErrorAndException.java#L27) | Pass |
| 081 | Handle a recoverable input problem | `ErrorAndException.java` | 3 · [`correctTicketCount()` L39](08-exceptions-and-file-io/ErrorAndException.java#L39) | Pass |

### 082 · Checked and unchecked exceptions

[CheckedAndUnchecked.java](08-exceptions-and-file-io/CheckedAndUnchecked.java) · 4 examples with output · Q1–4 · [Notes p. 3](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=3)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 082 | Compiler obligations for checked and unchecked exceptions | [Notes PDF](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=3) | Key rules, p. 3 | Pass |
| 082 | Handle a checked IOException | `CheckedAndUnchecked.java` | 1 · [`handleReadFailure()` L20](08-exceptions-and-file-io/CheckedAndUnchecked.java#L20) | Pass |
| 082 | Observe ArithmeticException | `CheckedAndUnchecked.java` | 2 · [`divideByZero()` L32](08-exceptions-and-file-io/CheckedAndUnchecked.java#L32) | Pass |
| 082 | Distinguish NullPointerException and ArrayIndexOutOfBoundsException | `CheckedAndUnchecked.java` | 3 · [`inspectRosters()` L44](08-exceptions-and-file-io/CheckedAndUnchecked.java#L44) | Pass |
| 082 | Handle NumberFormatException | `CheckedAndUnchecked.java` | 4 · [`parsePrice()` L62](08-exceptions-and-file-io/CheckedAndUnchecked.java#L62) | Pass |

### 083 · Declaring exceptions

[DeclaringExceptions.java](08-exceptions-and-file-io/DeclaringExceptions.java) · 3 examples with output · Q5 · [Notes p. 4](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=4)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 083 | Use throws in a method header even on a successful path | `DeclaringExceptions.java` | 1 · [`readAvailable()` L26](08-exceptions-and-file-io/DeclaringExceptions.java#L26), [`readLabel()` L18](08-exceptions-and-file-io/DeclaringExceptions.java#L18) | Pass |
| 083 | Handle a declared failure in the caller | `DeclaringExceptions.java` | 2 · [`displayStatus()` L37](08-exceptions-and-file-io/DeclaringExceptions.java#L37) | Pass |
| 083 | Declare and catch two checked types | `DeclaringExceptions.java` | 3 · [`loadReport()` L59](08-exceptions-and-file-io/DeclaringExceptions.java#L59), [`openReport()` L48](08-exceptions-and-file-io/DeclaringExceptions.java#L48) | Pass |

### 084 · Throwing exceptions

[ThrowingExceptions.java](08-exceptions-and-file-io/ThrowingExceptions.java) · 3 examples with output · Q5,7 · [Notes p. 5](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=5)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 084 | Throw a built-in IllegalArgumentException with a message | `ThrowingExceptions.java` | 1 · [`rejectCount()` L19](08-exceptions-and-file-io/ThrowingExceptions.java#L19) | Pass |
| 084 | Signal a printer state error | `ThrowingExceptions.java` | 2 · [`guardPrinter()` L33](08-exceptions-and-file-io/ThrowingExceptions.java#L33) | Pass |
| 084 | Use throw for the exception object and throws for the declaration | `ThrowingExceptions.java` | 3 · [`submitOrder()` L54](08-exceptions-and-file-io/ThrowingExceptions.java#L54), [`sendOrder()` L47](08-exceptions-and-file-io/ThrowingExceptions.java#L47) | Pass |

### 085 · Try-catch

[TryCatch.java](08-exceptions-and-file-io/TryCatch.java) · 3 examples with output · Q2–4 · [Notes p. 6](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=6)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 085 | Continue after try-catch | `TryCatch.java` | 1 · [`continueAfterCatch()` L17](08-exceptions-and-file-io/TryCatch.java#L17) | Pass |
| 085 | Match different failures with multiple catch blocks | `TryCatch.java` | 2 · [`matchTicketFailure()` L31](08-exceptions-and-file-io/TryCatch.java#L31) | Pass |
| 085 | Order specific handlers before general ones | `TryCatch.java` | 3 · [`validateBookings()` L50](08-exceptions-and-file-io/TryCatch.java#L50) | Pass |

### 086 · Exception propagation

[ExceptionPropagation.java](08-exceptions-and-file-io/ExceptionPropagation.java) · 3 examples with output · Q5 · [Notes p. 7](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=7)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 086 | Call stack search and termination of a thread with an unhandled exception | [Notes PDF](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=7) | Key rules, p. 7 | Pass |
| 086 | Propagate a failure to the caller | `ExceptionPropagation.java` | 1 · [`catchInCaller()` L20](08-exceptions-and-file-io/ExceptionPropagation.java#L20) | Pass |
| 086 | Trace propagation through two calls | `ExceptionPropagation.java` | 2 · [`traceCalls()` L38](08-exceptions-and-file-io/ExceptionPropagation.java#L38) | Pass |
| 086 | Stop at the nearest matching handler | `ExceptionPropagation.java` | 3 · [`useNearestHandler()` L62](08-exceptions-and-file-io/ExceptionPropagation.java#L62) | Pass |

### 087 · Exception details

[ExceptionDetails.java](08-exceptions-and-file-io/ExceptionDetails.java) · 3 examples with output · Q5,7 · [Notes p. 8](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=8)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 087 | Read getMessage() | `ExceptionDetails.java` | 1 · [`showMessage()` L16](08-exceptions-and-file-io/ExceptionDetails.java#L16) | Pass |
| 087 | Read the type and message with toString() | `ExceptionDetails.java` | 2 · [`showType()` L24](08-exceptions-and-file-io/ExceptionDetails.java#L24) | Pass |
| 087 | Use printStackTrace() and locate the failing method and line | `ExceptionDetails.java` | 3 · [`traceBooking()` L40](08-exceptions-and-file-io/ExceptionDetails.java#L40), [`parseSeats()` L31](08-exceptions-and-file-io/ExceptionDetails.java#L31) | Pass |

### 088 · Finally

[Finally.java](08-exceptions-and-file-io/Finally.java) · 3 examples with output · Q6 · [Notes p. 9](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=9)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 088 | Clean up with finally after ordinary completion | `Finally.java` | 1 · [`finishNormally()` L16](08-exceptions-and-file-io/Finally.java#L16) | Pass |
| 088 | Clean up after a caught failure | `Finally.java` | 2 · [`finishAfterCatch()` L29](08-exceptions-and-file-io/Finally.java#L29) | Pass |
| 088 | Release the printer before a propagated failure reaches the caller | `Finally.java` | 3 · [`releaseOnFailure()` L51](08-exceptions-and-file-io/Finally.java#L51), [`printTicket()` L42](08-exceptions-and-file-io/Finally.java#L42) | Pass |

### 089 · When to use exceptions

[WhenToUseExceptions.java](08-exceptions-and-file-io/WhenToUseExceptions.java) · 3 examples with output · Q3 · [Notes p. 10](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=10)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 089 | Validate an ordinary range with a condition | `WhenToUseExceptions.java` | 1 · [`checkMark()` L20](08-exceptions-and-file-io/WhenToUseExceptions.java#L20) | Pass |
| 089 | Handle an empty group before division | `WhenToUseExceptions.java` | 2 · [`checkGroupSize()` L33](08-exceptions-and-file-io/WhenToUseExceptions.java#L33) | Pass |
| 089 | Reserve exception handling for unexpected service failure | `WhenToUseExceptions.java` | 3 · [`saveRegistration()` L55](08-exceptions-and-file-io/WhenToUseExceptions.java#L55) | Pass |

### 090 · Chained exceptions

[ChainedExceptions.java](08-exceptions-and-file-io/ChainedExceptions.java) · 3 examples with output · Q7 · [Notes p. 11](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=11)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 090 | Inspect the original failure with getCause() | `ChainedExceptions.java` | 1 · [`readCause()` L16](08-exceptions-and-file-io/ChainedExceptions.java#L16) | Pass |
| 090 | Check for an absent cause | `ChainedExceptions.java` | 2 · [`checkForCause()` L27](08-exceptions-and-file-io/ChainedExceptions.java#L27) | Pass |
| 090 | Catch a conversion failure, throw a contextual exception with its cause and inspect it | `ChainedExceptions.java` | 3 · [`importInvoice()` L47](08-exceptions-and-file-io/ChainedExceptions.java#L47), [`readAmount()` L36](08-exceptions-and-file-io/ChainedExceptions.java#L36) | Pass |

### 091 · File and directory properties

[FileProperties.java](08-exceptions-and-file-io/FileProperties.java) · 3 examples with output · Q8–9 · [Notes p. 12](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=12)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 091 | Represent relative and absolute paths with File | `FileProperties.java` | 1 · [`resolvePath()` L29](08-exceptions-and-file-io/FileProperties.java#L29) | Pass |
| 091 | Test existence and directory type | `FileProperties.java` | 2 · [`checkDirectory()` L42](08-exceptions-and-file-io/FileProperties.java#L42) | Pass |
| 091 | Check file type, size, read, write and execute permissions | `FileProperties.java` | 3 · [`inspectReport()` L56](08-exceptions-and-file-io/FileProperties.java#L56) | Pass |

### 092 · Creating directories

[CreatingDirectories.java](08-exceptions-and-file-io/CreatingDirectories.java) · 3 examples with output · Q8 · [Notes p. 13](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=13)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 092 | Create one directory with mkdir() and check success | `CreatingDirectories.java` | 1 · [`makeOneFolder()` L29](08-exceptions-and-file-io/CreatingDirectories.java#L29) | Pass |
| 092 | Compare mkdir() and mkdirs() when a parent is missing | `CreatingDirectories.java` | 2 · [`makeNestedFolders()` L40](08-exceptions-and-file-io/CreatingDirectories.java#L40) | Pass |
| 092 | Distinguish a pre-existing directory from creation failure | `CreatingDirectories.java` | 3 · [`prepareArchive()` L55](08-exceptions-and-file-io/CreatingDirectories.java#L55) | Pass |

### 093 · Renaming and deleting files and directories

[RenamingAndDeleting.java](08-exceptions-and-file-io/RenamingAndDeleting.java) · 3 examples with output · Q9 · [Notes p. 14](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=14)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 093 | Check renameTo() on a temporary file | `RenamingAndDeleting.java` | 1 · [`renameDraft()` L29](08-exceptions-and-file-io/RenamingAndDeleting.java#L29) | Pass |
| 093 | Rename and delete an empty directory and check return values | `RenamingAndDeleting.java` | 2 · [`moveFolder()` L48](08-exceptions-and-file-io/RenamingAndDeleting.java#L48) | Pass |
| 093 | Observe delete() failure for a nonempty directory, remove its file and retry | `RenamingAndDeleting.java` | 3 · [`clearExport()` L66](08-exceptions-and-file-io/RenamingAndDeleting.java#L66) | Pass |

### 094 · Writing with PrintWriter

[WritingWithPrintWriter.java](08-exceptions-and-file-io/WritingWithPrintWriter.java) · 3 examples with output · Q10 · [Notes p. 15](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=15)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 094 | Open a text file with PrintWriter, write a line and close | `WritingWithPrintWriter.java` | 1 · [`writeHeading()` L35](08-exceptions-and-file-io/WritingWithPrintWriter.java#L35) | Pass |
| 094 | Write numbers on separate lines | `WritingWithPrintWriter.java` | 2 · [`writeScores()` L49](08-exceptions-and-file-io/WritingWithPrintWriter.java#L49) | Pass |
| 094 | Combine text and totals and verify the saved receipt | `WritingWithPrintWriter.java` | 3 · [`writeReceipt()` L66](08-exceptions-and-file-io/WritingWithPrintWriter.java#L66) | Pass |

### 095 · Try-with-resources

[TryWithResources.java](08-exceptions-and-file-io/TryWithResources.java) · 3 examples with output · Q10–12 · [Notes p. 16](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=16)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 095 | Declare a resource and close it automatically after success | `TryWithResources.java` | 1 · [`saveNote()` L35](08-exceptions-and-file-io/TryWithResources.java#L35) | Pass |
| 095 | Close on failure and check the partial log | `TryWithResources.java` | 2 · [`keepPartialLog()` L47](08-exceptions-and-file-io/TryWithResources.java#L47) | Pass |
| 095 | Manage multiple resources in one statement | `TryWithResources.java` | 3 · [`splitReports()` L63](08-exceptions-and-file-io/TryWithResources.java#L63) | Pass |

### 096 · Reading files with Scanner

[ReadingWithScanner.java](08-exceptions-and-file-io/ReadingWithScanner.java) · 3 examples with output · Q10–11 · [Notes p. 17](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=17)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 096 | Open a file with Scanner, read words and close it | `ReadingWithScanner.java` | 1 · [`readWords()` L40](08-exceptions-and-file-io/ReadingWithScanner.java#L40) | Pass |
| 096 | Read complete lines with spaces | `ReadingWithScanner.java` | 2 · [`readNames()` L56](08-exceptions-and-file-io/ReadingWithScanner.java#L56) | Pass |
| 096 | Read and sum integer tokens | `ReadingWithScanner.java` | 3 · [`totalExpenses()` L70](08-exceptions-and-file-io/ReadingWithScanner.java#L70) | Pass |

### 097 · How Scanner reads

[HowScannerReads.java](08-exceptions-and-file-io/HowScannerReads.java) · 4 examples with output · Q11 · [Notes p. 18](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=18)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 097 | Use hasNext() and next() with default whitespace | `HowScannerReads.java` | 1 · [`splitWhitespace()` L41](08-exceptions-and-file-io/HowScannerReads.java#L41) | Pass |
| 097 | Use hasNextLine() and nextLine() to retain empty lines | `HowScannerReads.java` | 2 · [`keepBlankLines()` L57](08-exceptions-and-file-io/HowScannerReads.java#L57) | Pass |
| 097 | Use hasNextInt() and consume nonnumeric tokens | `HowScannerReads.java` | 3 · [`skipBadMarks()` L72](08-exceptions-and-file-io/HowScannerReads.java#L72) | Pass |
| 097 | Switch from token to line input after an ID | `HowScannerReads.java` | 4 · [`readStudent()` L92](08-exceptions-and-file-io/HowScannerReads.java#L92) | Pass |

### 098 · Replacing text in a file

[ReplacingText.java](08-exceptions-and-file-io/ReplacingText.java) · 3 examples with output · Q12 · [Notes p. 19](08-exceptions-and-file-io/08-exceptions-and-file-io-notes.pdf#page=19)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 098 | Read, find and replace a match, write a new file and check it | `ReplacingText.java` | 1 · [`replaceRoom()` L61](08-exceptions-and-file-io/ReplacingText.java#L61), [`replaceLines()` L39](08-exceptions-and-file-io/ReplacingText.java#L39) | Pass |
| 098 | Verify repeated and case-sensitive matches | `ReplacingText.java` | 2 · [`replaceRepeatedWords()` L77](08-exceptions-and-file-io/ReplacingText.java#L77), [`replaceLines()` L39](08-exceptions-and-file-io/ReplacingText.java#L39) | Pass |
| 098 | Verify changed and unchanged lines and end of file | `ReplacingText.java` | 3 · [`updateSchedule()` L92](08-exceptions-and-file-io/ReplacingText.java#L92), [`replaceLines()` L39](08-exceptions-and-file-io/ReplacingText.java#L39) | Pass |

## 09-generics-and-collections

Wrappers, generic declarations and constraints, collections and lists. [Practice.java](09-generics-and-collections/Practice.java) and [Solutions.java](09-generics-and-collections/Solutions.java) match from Q1 to Q13. [09-generics-and-collections-notes.pdf](09-generics-and-collections/09-generics-and-collections-notes.pdf) covers all 13 lessons.

### 099 · Wrappers and autoboxing

[WrappersAndAutoboxing.java](09-generics-and-collections/WrappersAndAutoboxing.java) · 4 examples with output · Q1 · [Notes p. 1](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=1)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 099 | Convert between primitive int and Integer explicitly | `WrappersAndAutoboxing.java` | 1 · [`wrapAndRead()` L16](09-generics-and-collections/WrappersAndAutoboxing.java#L16) | Pass |
| 099 | Box and unbox Double and Integer automatically | `WrappersAndAutoboxing.java` | 2 · [`calculateFare()` L25](09-generics-and-collections/WrappersAndAutoboxing.java#L25) | Pass |
| 099 | Unbox Boolean and Character | `WrappersAndAutoboxing.java` | 3 · [`checkBoarding()` L35](09-generics-and-collections/WrappersAndAutoboxing.java#L35) | Pass |
| 099 | Avoid unboxing a null mark | `WrappersAndAutoboxing.java` | 4 · [`reportMissingMark()` L47](09-generics-and-collections/WrappersAndAutoboxing.java#L47) | Pass |

### 100 · Generics and their benefits

[GenericsBenefits.java](09-generics-and-collections/GenericsBenefits.java) · 3 examples with output · Q2 · [Notes p. 2](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=2)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 100 | Compare a cast from Object with typed access | `GenericsBenefits.java` | 1 · [`readAnObject()` L18](09-generics-and-collections/GenericsBenefits.java#L18) | Pass |
| 100 | Improve reliability with compile-time type checks and fewer casts | `GenericsBenefits.java` | 2 · [`checkText()` L27](09-generics-and-collections/GenericsBenefits.java#L27) | Pass |
| 100 | Improve readability with explicit element types | `GenericsBenefits.java` | 3 · [`reportOrder()` L37](09-generics-and-collections/GenericsBenefits.java#L37) | Pass |

### 101 · Using generic classes

[UsingGenericClasses.java](09-generics-and-collections/UsingGenericClasses.java) · 3 examples with output · Q3 · [Notes p. 3](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=3)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 101 | Read type arguments and create a generic pair | `UsingGenericClasses.java` | 1 · [`pairTwoNames()` L18](09-generics-and-collections/UsingGenericClasses.java#L18) | Pass |
| 101 | Infer different types with the diamond operator | `UsingGenericClasses.java` | 2 · [`readSeat()` L28](09-generics-and-collections/UsingGenericClasses.java#L28) | Pass |
| 101 | Reuse the class with a different combination | `UsingGenericClasses.java` | 3 · [`recordTemperature()` L39](09-generics-and-collections/UsingGenericClasses.java#L39) | Pass |

### 102 · Defining generic classes

[GenericBox.java](09-generics-and-collections/GenericBox.java) · 3 examples with output · Q4 · [Notes p. 4](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=4)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 102 | Declare a generic class with &lt;T&gt;, typed field, constructor and getter | `GenericBox.java` | 1 · [`readInitialValue()` L30](09-generics-and-collections/GenericBox.java#L30), [`get()` L15](09-generics-and-collections/GenericBox.java#L15) | Pass |
| 102 | Update a value through the setter | `GenericBox.java` | 2 · [`updateStock()` L39](09-generics-and-collections/GenericBox.java#L39), [`set()` L19](09-generics-and-collections/GenericBox.java#L19) | Pass |
| 102 | Keep separate instances independent | `GenericBox.java` | 3 · [`changePickupPoint()` L49](09-generics-and-collections/GenericBox.java#L49) | Pass |

### 103 · Generic interfaces

[GenericInterfaces.java](09-generics-and-collections/GenericInterfaces.java) · 3 examples with output · Q5 · [Notes p. 5](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=5)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 103 | Declare a generic interface signature and implement it for Integer | `GenericInterfaces.java` | 1 · [`testPassingMark()` L31](09-generics-and-collections/GenericInterfaces.java#L31) | Pass |
| 103 | Implement the same rule for String | `GenericInterfaces.java` | 2 · [`validateRoomCode()` L41](09-generics-and-collections/GenericInterfaces.java#L41) | Pass |
| 103 | Use a chosen interface type as a parameter | `GenericInterfaces.java` | 3 · [`printExamResult()` L59](09-generics-and-collections/GenericInterfaces.java#L59) | Pass |

### 104 · Generic methods

[GenericMethods.java](09-generics-and-collections/GenericMethods.java) · 3 examples with output · Q6 · [Notes p. 6](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=6)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 104 | Give a generic method a type parameter, argument and return type, then call with different types | `GenericMethods.java` | 1 · [`inferType()` L19](09-generics-and-collections/GenericMethods.java#L19), [`echo()` L14](09-generics-and-collections/GenericMethods.java#L14) | Pass |
| 104 | Return a typed array element | `GenericMethods.java` | 2 · [`readLastEntry()` L33](09-generics-and-collections/GenericMethods.java#L33), [`last()` L27](09-generics-and-collections/GenericMethods.java#L27) | Pass |
| 104 | Use two independent type parameters | `GenericMethods.java` | 3 · [`printReceipt()` L48](09-generics-and-collections/GenericMethods.java#L48) | Pass |

### 105 · Bounded types

[BoundedTypes.java](09-generics-and-collections/BoundedTypes.java) · 3 examples with output · Q7 · [Notes p. 7](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=7)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 105 | Use an extends Number bound and call doubleValue() | `BoundedTypes.java` | 1 · [`convertNumbers()` L19](09-generics-and-collections/BoundedTypes.java#L19), [`twice()` L14](09-generics-and-collections/BoundedTypes.java#L14) | Pass |
| 105 | Return an input with the bounded type | `BoundedTypes.java` | 2 · [`keepOriginalType()` L37](09-generics-and-collections/BoundedTypes.java#L37) | Pass |
| 105 | Use operations guaranteed by the bound to average readings | `BoundedTypes.java` | 3 · [`averageReadings()` L57](09-generics-and-collections/BoundedTypes.java#L57), [`mean()` L47](09-generics-and-collections/BoundedTypes.java#L47) | Pass |

### 106 · Raw types

[RawTypes.java](09-generics-and-collections/RawTypes.java) · 4 examples with output · Q8 · [Notes p. 8](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=8)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 106 | Use a raw parameter for backward compatibility and omit the type argument | `RawTypes.java` | 1 · [`readLegacyValue()` L23](09-generics-and-collections/RawTypes.java#L23), [`legacyRead()` L18](09-generics-and-collections/RawTypes.java#L18) | Fixed, pass |
| 106 | Observe an unchecked write, type mixing and a later ClassCastException | `RawTypes.java` | 2 · [`showUnsafeWrite()` L32](09-generics-and-collections/RawTypes.java#L32) | Fixed, pass |
| 106 | Compare a wildcard that prevents the unsafe write | `RawTypes.java` | 3 · [`useWildcardView()` L47](09-generics-and-collections/RawTypes.java#L47) | Pass |
| 106 | Keep the type argument for compile-time checks | `RawTypes.java` | 4 · [`keepTicketTyped()` L57](09-generics-and-collections/RawTypes.java#L57) | Pass |

### 107 · Generic wildcards

[GenericWildcards.java](09-generics-and-collections/GenericWildcards.java) · 4 examples with output · Q9 · [Notes p. 9](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=9)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 107 | Explain invariance and why a wildcard is needed using the box from 102 | `GenericWildcards.java` | 1 · [`showInvariance()` L17](09-generics-and-collections/GenericWildcards.java#L17) | Pass |
| 107 | Read an unknown type through &lt;?&gt; as Object | `GenericWildcards.java` | 2 · [`readUnknownValue()` L27](09-generics-and-collections/GenericWildcards.java#L27) | Pass |
| 107 | Read a Number through &lt;? extends Number&gt; with restricted writes | `GenericWildcards.java` | 3 · [`readNumericValue()` L37](09-generics-and-collections/GenericWildcards.java#L37) | Pass |
| 107 | Write Integer through &lt;? super Integer&gt; and explain the Object read limit | `GenericWildcards.java` | 4 · [`saveScore()` L53](09-generics-and-collections/GenericWildcards.java#L53), [`saveMark()` L47](09-generics-and-collections/GenericWildcards.java#L47) | Pass |

### 108 · Type erasure

[TypeErasure.java](09-generics-and-collections/TypeErasure.java) · 3 examples with output · Q10 · [Notes p. 10](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=10)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 108 | Compilation, erasure, inserted casts and retained runtime information | [Notes PDF](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=10) | Key rules, p. 10 | Pass |
| 108 | Show two type arguments sharing the same runtime class | `TypeErasure.java` | 1 · [`compareBoxClasses()` L16](09-generics-and-collections/TypeErasure.java#L16) | Pass |
| 108 | Inspect actual stored value types | `TypeErasure.java` | 2 · [`inspectValues()` L28](09-generics-and-collections/TypeErasure.java#L28) | Pass |
| 108 | Use a typed result after erasure | `TypeErasure.java` | 3 · [`readDestination()` L40](09-generics-and-collections/TypeErasure.java#L40) | Pass |

### 109 · Generic restrictions

[GenericRestrictions.java](09-generics-and-collections/GenericRestrictions.java) · 4 examples with output · Q11 · [Notes p. 11](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=11)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 109 | Use a wrapper because primitive type arguments are illegal | `GenericRestrictions.java` | 1 · [`useAWrapper()` L28](09-generics-and-collections/GenericRestrictions.java#L28) | Pass |
| 109 | Avoid new T() and generic array creation by passing values and arrays | `GenericRestrictions.java` | 2 · [`supplyObjects()` L43](09-generics-and-collections/GenericRestrictions.java#L43), [`storeFirst()` L36](09-generics-and-collections/GenericRestrictions.java#L36) | Pass |
| 109 | Check a wildcard type and the actual contents at runtime | `GenericRestrictions.java` | 3 · [`identifyParcel()` L52](09-generics-and-collections/GenericRestrictions.java#L52) | Pass |
| 109 | Avoid erased signature conflicts and using the class type parameter in static fields | `GenericRestrictions.java` | 4 · [`printDispatch()` L73](09-generics-and-collections/GenericRestrictions.java#L73), [`printLabel()` L68](09-generics-and-collections/GenericRestrictions.java#L68) | Pass |

### 110 · Collections basics

[CollectionsBasics.java](09-generics-and-collections/CollectionsBasics.java) · 3 examples with output · Q12 · [Notes p. 12](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=12)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 110 | Compare fixed array length and dynamic collection size | `CollectionsBasics.java` | 1 · [`compareSizes()` L20](09-generics-and-collections/CollectionsBasics.java#L20) | Pass |
| 110 | Use a generic Collection and its element type | `CollectionsBasics.java` | 2 · [`countSubmissions()` L36](09-generics-and-collections/CollectionsBasics.java#L36) | Pass |
| 110 | Use List for positions and duplicates | `CollectionsBasics.java` | 3 · [`readWaitingList()` L47](09-generics-and-collections/CollectionsBasics.java#L47) | Pass |

### 111 · ArrayList operations

[ArrayListOperations.java](09-generics-and-collections/ArrayListOperations.java) · 4 examples with output · Q13 · [Notes p. 13](09-generics-and-collections/09-generics-and-collections-notes.pdf#page=13)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 111 | Add, insert, get, set and measure size | `ArrayListOperations.java` | 1 · [`editStops()` L29](09-generics-and-collections/ArrayListOperations.java#L29) | Pass |
| 111 | Find with contains and indexOf | `ArrayListOperations.java` | 2 · [`findRoom()` L43](09-generics-and-collections/ArrayListOperations.java#L43) | Pass |
| 111 | Remove by index or value | `ArrayListOperations.java` | 3 · [`removeTicket()` L61](09-generics-and-collections/ArrayListOperations.java#L61) | Pass |
| 111 | Store and traverse custom student objects and find an ID | `ArrayListOperations.java` | 4 · [`findStudent()` L78](09-generics-and-collections/ArrayListOperations.java#L78) | Pass |

## 10-multithreading

Tasks, thread lifecycle, UI dispatch, pools, races and locks. [Practice.java](10-multithreading/Practice.java) and [Solutions.java](10-multithreading/Solutions.java) match from Q1 to Q9. [10-multithreading-notes.pdf](10-multithreading/10-multithreading-notes.pdf) covers all 9 lessons.

### 112 · Threads

[Threads.java](10-multithreading/Threads.java) · 3 examples with output · Q1 · [Notes p. 1](10-multithreading/10-multithreading-notes.pdf#page=1)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 112 | Identify the main thread | `Threads.java` | 1 · [`identifyMain()` L19](10-multithreading/Threads.java#L19) | Pass |
| 112 | Run a sequence on one thread | `Threads.java` | 2 · [`prepareTea()` L27](10-multithreading/Threads.java#L27) | Pass |
| 112 | Run concurrent tasks on multiple threads and observe variable ordering | `Threads.java` | 3 · [`prepareOrder()` L36](10-multithreading/Threads.java#L36) | Pass |

### 113 · Runnable tasks

[RunnableTasks.java](10-multithreading/RunnableTasks.java) · 3 examples with output · Q2 · [Notes p. 2](10-multithreading/10-multithreading-notes.pdf#page=2)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 113 | Implement Runnable, define run() and create a task | `RunnableTasks.java` | 1 · [`createNotice()` L19](10-multithreading/RunnableTasks.java#L19) | Pass |
| 113 | Reuse one task with stored data | `RunnableTasks.java` | 2 · [`repeatReminder()` L30](10-multithreading/RunnableTasks.java#L30) | Pass |
| 113 | Invoke a list of tasks | `RunnableTasks.java` | 3 · [`sendReminders()` L40](10-multithreading/RunnableTasks.java#L40) | Pass |

### 114 · Creating threads

[CreatingThreads.java](10-multithreading/CreatingThreads.java) · 3 examples with output · Q3 · [Notes p. 3](10-multithreading/10-multithreading-notes.pdf#page=3)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 114 | Construct a Thread with a task and call run() directly | `CreatingThreads.java` | 1 · [`callDirectly()` L19](10-multithreading/CreatingThreads.java#L19) | Pass |
| 114 | Use start() to run on a new thread | `CreatingThreads.java` | 2 · [`startClerk()` L28](10-multithreading/CreatingThreads.java#L28) | Pass |
| 114 | Start and join multiple workers | `CreatingThreads.java` | 3 · [`openDesks()` L37](10-multithreading/CreatingThreads.java#L37) | Pass |

### 115 · Controlling threads

[ControllingThreads.java](10-multithreading/ControllingThreads.java) · 4 examples with output · Q4 · [Notes p. 4](10-multithreading/10-multithreading-notes.pdf#page=4)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 115 | Pause the caller with sleep | `ControllingThreads.java` | 1 · [`pauseBriefly()` L20](10-multithreading/ControllingThreads.java#L20) | Pass |
| 115 | Check isAlive before start and after join | `ControllingThreads.java` | 2 · [`trackDelivery()` L30](10-multithreading/ControllingThreads.java#L30) | Pass |
| 115 | Request cancellation with interrupt and handle InterruptedException | `ControllingThreads.java` | 3 · [`cancelReminder()` L44](10-multithreading/ControllingThreads.java#L44) | Pass |
| 115 | Use yield and setPriority as hints without guaranteed order | `ControllingThreads.java` | 4 · [`suggestPriority()` L66](10-multithreading/ControllingThreads.java#L66) | Pass |

### 116 · JavaFX Application Thread

[JavaFXApplicationThread.java](10-multithreading/JavaFXApplicationThread.java) · 3 examples with output · Q5 · [Notes p. 5](10-multithreading/10-multithreading-notes.pdf#page=5)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 116 | Minimal OpenJFX 25 setup, launch and UI lifecycle | [Notes PDF](10-multithreading/10-multithreading-notes.pdf#page=5) | Key rules, p. 5 | Pass |
| 116 | Identify the JavaFX Application Thread | `JavaFXApplicationThread.java` | 1 · [`identifyUiThread()` L39](10-multithreading/JavaFXApplicationThread.java#L39), [`start()` L29](10-multithreading/JavaFXApplicationThread.java#L29) | Pass |
| 116 | Queue a Runnable with Platform.runLater() and explain the lambda | `JavaFXApplicationThread.java` | 2 · [`deferMessage()` L46](10-multithreading/JavaFXApplicationThread.java#L46) | Pass |
| 116 | Post a worker result to the UI thread and update a visible label | `JavaFXApplicationThread.java` | 3 · [`calculateTotal()` L56](10-multithreading/JavaFXApplicationThread.java#L56) | Pass |

### 117 · Thread pools

[ThreadPools.java](10-multithreading/ThreadPools.java) · 3 examples with output · Q6 · [Notes p. 6](10-multithreading/10-multithreading-notes.pdf#page=6)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 117 | Create a fixed ExecutorService, submit a task and shut down | `ThreadPools.java` | 1 · [`runOneJob()` L30](10-multithreading/ThreadPools.java#L30) | Pass |
| 117 | Demonstrate worker reuse | `ThreadPools.java` | 2 · [`reuseWorker()` L44](10-multithreading/ThreadPools.java#L44) | Pass |
| 117 | Run multiple tasks and await completion | `ThreadPools.java` | 3 · [`packOrders()` L60](10-multithreading/ThreadPools.java#L60), [`waitForPool()` L17](10-multithreading/ThreadPools.java#L17) | Pass, variable order |

### 118 · Race conditions

[RaceConditions.java](10-multithreading/RaceConditions.java) · 3 examples with output · Q7 · [Notes p. 7](10-multithreading/10-multithreading-notes.pdf#page=7)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 118 | Read shared data after a worker update | `RaceConditions.java` | 1 · [`shareCounter()` L22](10-multithreading/RaceConditions.java#L22) | Pass |
| 118 | Trace a lost update from two stale reads | `RaceConditions.java` | 2 · [`traceLostUpdate()` L34](10-multithreading/RaceConditions.java#L34) | Pass |
| 118 | Force overlapping read-modify-write operations and identify the critical section | `RaceConditions.java` | 3 · [`countArrivals()` L47](10-multithreading/RaceConditions.java#L47) | Pass |

### 119 · Synchronized methods and blocks

[SynchronizedMethodsAndBlocks.java](10-multithreading/SynchronizedMethodsAndBlocks.java) · 3 examples with output · Q8 · [Notes p. 8](10-multithreading/10-multithreading-notes.pdf#page=8)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 119 | Serialize conflicting updates with a synchronized instance method | `SynchronizedMethodsAndBlocks.java` | 1 · [`countVisits()` L19](10-multithreading/SynchronizedMethodsAndBlocks.java#L19), [`enter()` L67](10-multithreading/SynchronizedMethodsAndBlocks.java#L67) | Pass |
| 119 | Distinguish locks on separate instances | `SynchronizedMethodsAndBlocks.java` | 2 · [`useSeparateGates()` L33](10-multithreading/SynchronizedMethodsAndBlocks.java#L33) | Pass |
| 119 | Use a synchronized block on a shared lock object | `SynchronizedMethodsAndBlocks.java` | 3 · [`sellLastSeat()` L48](10-multithreading/SynchronizedMethodsAndBlocks.java#L48), [`buy()` L76](10-multithreading/SynchronizedMethodsAndBlocks.java#L76) | Pass |

### 120 · Explicit locks

[ExplicitLocks.java](10-multithreading/ExplicitLocks.java) · 3 examples with output · Q9 · [Notes p. 9](10-multithreading/10-multithreading-notes.pdf#page=9)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 120 | Acquire a Lock with ReentrantLock and release it in finally | `ExplicitLocks.java` | 1 · [`protectUpdate()` L23](10-multithreading/ExplicitLocks.java#L23) | Pass |
| 120 | Release on early return | `ExplicitLocks.java` | 2 · [`rejectAndRetry()` L38](10-multithreading/ExplicitLocks.java#L38), [`spend()` L69](10-multithreading/ExplicitLocks.java#L69) | Pass |
| 120 | Protect concurrent wallet updates with one lock | `ExplicitLocks.java` | 3 · [`payAtTwoShops()` L50](10-multithreading/ExplicitLocks.java#L50) | Pass |

## 11-nested-classes-and-lambda

Nested forms, shadowing, functional contracts and lambdas. [Practice.java](11-nested-classes-and-lambda/Practice.java) and [Solutions.java](11-nested-classes-and-lambda/Solutions.java) match from Q1 to Q10. [11-nested-classes-and-lambda-notes.pdf](11-nested-classes-and-lambda/11-nested-classes-and-lambda-notes.pdf) covers all 8 lessons.

### 121 · Nested classes

[NestedClasses.java](11-nested-classes-and-lambda/NestedClasses.java) · 3 examples with output · Q1 · [Notes p. 1](11-nested-classes-and-lambda/11-nested-classes-and-lambda-notes.pdf#page=1)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 121 | Declare and name a class inside an enclosing class | `NestedClasses.java` | 1 · [`nameTheType()` L18](11-nested-classes-and-lambda/NestedClasses.java#L18) | Pass |
| 121 | Group related nested classes | `NestedClasses.java` | 2 · [`readMapDetails()` L26](11-nested-classes-and-lambda/NestedClasses.java#L26) | Pass |
| 121 | Compare inner and static nested instances | `NestedClasses.java` | 3 · [`planTrip()` L36](11-nested-classes-and-lambda/NestedClasses.java#L36) | Pass |

### 122 · Inner classes

[InnerClasses.java](11-nested-classes-and-lambda/InnerClasses.java) · 3 examples with output · Q2,10 · [Notes p. 2](11-nested-classes-and-lambda/11-nested-classes-and-lambda-notes.pdf#page=2)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 122 | Declare a non-static inner class and create it from an enclosing instance | `InnerClasses.java` | 1 · [`attachCounter()` L18](11-nested-classes-and-lambda/InnerClasses.java#L18) | Pass |
| 122 | Access shared enclosing state | `InnerClasses.java` | 2 · [`shareDoorTotal()` L28](11-nested-classes-and-lambda/InnerClasses.java#L28) | Pass |
| 122 | Keep state separate across enclosing objects | `InnerClasses.java` | 3 · [`compareDoors()` L42](11-nested-classes-and-lambda/InnerClasses.java#L42) | Pass |

### 123 · Static nested classes

[StaticNestedClasses.java](11-nested-classes-and-lambda/StaticNestedClasses.java) · 3 examples with output · Q3 · [Notes p. 3](11-nested-classes-and-lambda/11-nested-classes-and-lambda-notes.pdf#page=3)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 123 | Declare and construct a static nested class | `StaticNestedClasses.java` | 1 · [`makeLabel()` L18](11-nested-classes-and-lambda/StaticNestedClasses.java#L18) | Pass |
| 123 | Access an enclosing static member | `StaticNestedClasses.java` | 2 · [`readUnit()` L27](11-nested-classes-and-lambda/StaticNestedClasses.java#L27) | Pass |
| 123 | Read instance fields through a supplied object | `StaticNestedClasses.java` | 3 · [`weighParcels()` L35](11-nested-classes-and-lambda/StaticNestedClasses.java#L35) | Pass |

### 123A · Local and anonymous classes

[LocalAndAnonymousClasses.java](11-nested-classes-and-lambda/LocalAndAnonymousClasses.java) · 3 examples with output · Q4–5 · [Notes p. 4](11-nested-classes-and-lambda/11-nested-classes-and-lambda-notes.pdf#page=4)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 123A | Declare a local class in a method and capture an effectively final variable | `LocalAndAnonymousClasses.java` | 1 · [`printSlips()` L18](11-nested-classes-and-lambda/LocalAndAnonymousClasses.java#L18) | Pass |
| 123A | Implement Runnable anonymously and capture a local | `LocalAndAnonymousClasses.java` | 2 · [`announceRoom()` L39](11-nested-classes-and-lambda/LocalAndAnonymousClasses.java#L39) | Pass |
| 123A | Compare the equivalent lambda with the anonymous implementation | `LocalAndAnonymousClasses.java` | 3 · [`shortenNotice()` L54](11-nested-classes-and-lambda/LocalAndAnonymousClasses.java#L54) | Pass |

### 124 · Shadowing

[Shadowing.java](11-nested-classes-and-lambda/Shadowing.java) · 3 examples with output · Q6 · [Notes p. 5](11-nested-classes-and-lambda/11-nested-classes-and-lambda-notes.pdf#page=5)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 124 | Compare a local and field with the same name | `Shadowing.java` | 1 · [`comparePrices()` L18](11-nested-classes-and-lambda/Shadowing.java#L18) | Pass |
| 124 | Qualify the field with this | `Shadowing.java` | 2 · [`changePrice()` L27](11-nested-classes-and-lambda/Shadowing.java#L27) | Pass |
| 124 | Distinguish parameter, inner field and outer field with this and OuterClass.this | `Shadowing.java` | 3 · [`showOffer()` L36](11-nested-classes-and-lambda/Shadowing.java#L36) | Pass |

### 125 · Functional interfaces

[FunctionalInterfaces.java](11-nested-classes-and-lambda/FunctionalInterfaces.java) · 3 examples with output · Q7 · [Notes p. 6](11-nested-classes-and-lambda/11-nested-classes-and-lambda-notes.pdf#page=6)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 125 | Mark a single-abstract-method interface with @FunctionalInterface and implement its operation | `FunctionalInterfaces.java` | 1 · [`applyBonus()` L18](11-nested-classes-and-lambda/FunctionalInterfaces.java#L18) | Pass |
| 125 | Switch implementations | `FunctionalInterfaces.java` | 2 · [`switchRules()` L26](11-nested-classes-and-lambda/FunctionalInterfaces.java#L26) | Pass |
| 125 | Pass an operation to checkout | `FunctionalInterfaces.java` | 3 · [`priceOrder()` L37](11-nested-classes-and-lambda/FunctionalInterfaces.java#L37) | Pass |

### 126 · Lambda expressions

[LambdaExpressions.java](11-nested-classes-and-lambda/LambdaExpressions.java) · 4 examples with output · Q8,10 · [Notes p. 7](11-nested-classes-and-lambda/11-nested-classes-and-lambda-notes.pdf#page=7)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 126 | Use an arrow with zero parameters | `LambdaExpressions.java` | 1 · [`ringBell()` L19](11-nested-classes-and-lambda/LambdaExpressions.java#L19) | Pass |
| 126 | Use one parameter and an expression result | `LambdaExpressions.java` | 2 · [`doublePoints()` L27](11-nested-classes-and-lambda/LambdaExpressions.java#L27) | Pass |
| 126 | Use multiple parameters, a block body and explicit returns | `LambdaExpressions.java` | 3 · [`capScore()` L35](11-nested-classes-and-lambda/LambdaExpressions.java#L35) | Pass |
| 126 | Capture an effectively final local | `LambdaExpressions.java` | 4 · [`calculateFee()` L51](11-nested-classes-and-lambda/LambdaExpressions.java#L51) | Pass |

### 127 · Lambda applications

[LambdaApplications.java](11-nested-classes-and-lambda/LambdaApplications.java) · 4 examples with output · Q9–10 · [Notes p. 8](11-nested-classes-and-lambda/11-nested-classes-and-lambda-notes.pdf#page=8)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 127 | Calculate a line total | `LambdaApplications.java` | 1 · [`calculateCost()` L21](11-nested-classes-and-lambda/LambdaApplications.java#L21) | Pass |
| 127 | Test a boolean condition | `LambdaApplications.java` | 2 · [`checkPassMark()` L29](11-nested-classes-and-lambda/LambdaApplications.java#L29) | Pass |
| 127 | Process an ArrayList with forEach | `LambdaApplications.java` | 3 · [`printPassingScores()` L39](11-nested-classes-and-lambda/LambdaApplications.java#L39) | Pass |
| 127 | Shorten an interface implementation and run a task | `LambdaApplications.java` | 4 · [`runReport()` L56](11-nested-classes-and-lambda/LambdaApplications.java#L56) | Pass |

## 12-javafx

Window structure, layouts, controls, events and validation. [Practice.java](12-javafx/Practice.java) and [Solutions.java](12-javafx/Solutions.java) match from Q1 to Q8. [12-javafx-notes.pdf](12-javafx/12-javafx-notes.pdf) covers all 7 lessons.

### 128 · Application, Stage, and Scene

[ApplicationStageScene.java](12-javafx/ApplicationStageScene.java) · 3 examples with output · Q1 · [Notes p. 1](12-javafx/12-javafx-notes.pdf#page=1)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 128 | OpenJFX 25 setup and Application lifecycle from launch() to start() | [Notes PDF](12-javafx/12-javafx-notes.pdf#page=1) | Key rules, p. 1 | Pass |
| 128 | Set the Stage title | `ApplicationStageScene.java` | 1 · [`nameWindow()` L41](12-javafx/ApplicationStageScene.java#L41), [`main()` L29](12-javafx/ApplicationStageScene.java#L29), [`start()` L34](12-javafx/ApplicationStageScene.java#L34) | Pass |
| 128 | Create the Scene and root | `ApplicationStageScene.java` | 2 · [`makeNotice()` L50](12-javafx/ApplicationStageScene.java#L50) | Pass |
| 128 | Attach the scene and show the window | `ApplicationStageScene.java` | 3 · [`showNotice()` L62](12-javafx/ApplicationStageScene.java#L62) | Pass |

### 129 · Basic layouts

[BasicLayouts.java](12-javafx/BasicLayouts.java) · 3 examples with output · Q1,3–4 · [Notes p. 2](12-javafx/12-javafx-notes.pdf#page=2)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 129 | Align controls horizontally with HBox and spacing | `BasicLayouts.java` | 1 · [`timeRow()` L41](12-javafx/BasicLayouts.java#L41) | Pass |
| 129 | Stack and align controls with VBox | `BasicLayouts.java` | 2 · [`dayColumn()` L51](12-javafx/BasicLayouts.java#L51) | Pass |
| 129 | Place controls in a GridPane with gaps and alignment | `BasicLayouts.java` | 3 · [`roomGrid()` L62](12-javafx/BasicLayouts.java#L62) | Pass |

### 130 · Label

[LabelDemo.java](12-javafx/LabelDemo.java) · 3 examples with output · Q2 · [Notes p. 3](12-javafx/12-javafx-notes.pdf#page=3)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 130 | Create and display a Label | `LabelDemo.java` | 1 · [`heading()` L40](12-javafx/LabelDemo.java#L40) | Pass |
| 130 | Set text after construction | `LabelDemo.java` | 2 · [`openingHours()` L47](12-javafx/LabelDemo.java#L47) | Pass |
| 130 | Update the displayed stock count | `LabelDemo.java` | 3 · [`remainingCopies()` L58](12-javafx/LabelDemo.java#L58) | Pass |

### 131 · Button

[ButtonDemo.java](12-javafx/ButtonDemo.java) · 3 examples with output · Q3 · [Notes p. 4](12-javafx/12-javafx-notes.pdf#page=4)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 131 | Create a Button with a caption | `ButtonDemo.java` | 1 · [`helpButton()` L41](12-javafx/ButtonDemo.java#L41) | Pass |
| 131 | Change button text with setText() | `ButtonDemo.java` | 2 · [`enrollmentButton()` L48](12-javafx/ButtonDemo.java#L48) | Pass |
| 131 | Add buttons to a layout | `ButtonDemo.java` | 3 · [`decisionRow()` L60](12-javafx/ButtonDemo.java#L60) | Pass |

### 132 · TextField

[TextFieldDemo.java](12-javafx/TextFieldDemo.java) · 3 examples with output · Q5,7 · [Notes p. 5](12-javafx/12-javafx-notes.pdf#page=5)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 132 | Create a TextField and accept typed input | `TextFieldDemo.java` | 1 · [`nameEntry()` L43](12-javafx/TextFieldDemo.java#L43) | Pass |
| 132 | Read the current value with getText() | `TextFieldDemo.java` | 2 · [`readCourse()` L54](12-javafx/TextFieldDemo.java#L54) | Pass |
| 132 | Clear the field on a click | `TextFieldDemo.java` | 3 · [`clearRoom()` L69](12-javafx/TextFieldDemo.java#L69) | Pass |

### 133 · Event handling

[EventHandling.java](12-javafx/EventHandling.java) · 3 examples with output · Q6–7 · [Notes p. 6](12-javafx/12-javafx-notes.pdf#page=6)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 133 | Register an anonymous handler with setOnAction() and update a label | `EventHandling.java` | 1 · [`openDesk()` L45](12-javafx/EventHandling.java#L45) | Pass |
| 133 | Respond to a click with a lambda | `EventHandling.java` | 2 · [`closeDesk()` L63](12-javafx/EventHandling.java#L63) | Pass |
| 133 | Read input and update a ticket label | `EventHandling.java` | 3 · [`issueTicket()` L76](12-javafx/EventHandling.java#L76) | Pass |

### 134 · Simple validation

[SimpleValidation.java](12-javafx/SimpleValidation.java) · 3 examples with output · Q8 · [Notes p. 7](12-javafx/12-javafx-notes.pdf#page=7)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 134 | Detect empty and whitespace-only input | `SimpleValidation.java` | 1 · [`checkName()` L45](12-javafx/SimpleValidation.java#L45) | Pass |
| 134 | Check numeric syntax and range with distinct messages | `SimpleValidation.java` | 2 · [`checkSeats()` L56](12-javafx/SimpleValidation.java#L56) | Pass |
| 134 | Validate one interactive seat request form | `SimpleValidation.java` | 3 · [`seatForm()` L79](12-javafx/SimpleValidation.java#L79) | Pass |

## 13-database-jdbc

Table design, connection management, binding, cursor reads and checked CRUD. [Practice.java](13-database-jdbc/Practice.java) and [Solutions.java](13-database-jdbc/Solutions.java) match from Q1 to Q10. [13-database-jdbc-notes.pdf](13-database-jdbc/13-database-jdbc-notes.pdf) covers all 5 lessons.

### 135 · Database and SQL basics

[DatabaseAndSqlBasics.java](13-database-jdbc/DatabaseAndSqlBasics.java) · 4 examples with output · Q1–2 · [Notes p. 1](13-database-jdbc/13-database-jdbc-notes.pdf#page=1)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 135 | Table, row, column and primary key semantics | [Notes PDF](13-database-jdbc/13-database-jdbc-notes.pdf#page=1) | Key rules, p. 1 | Pass |
| 135 | Create a simple table with a primary key | `DatabaseAndSqlBasics.java` | 1 · [`createTable()` L37](13-database-jdbc/DatabaseAndSqlBasics.java#L37) | Pass |
| 135 | INSERT two rows | `DatabaseAndSqlBasics.java` | 2 · [`addStudents()` L46](13-database-jdbc/DatabaseAndSqlBasics.java#L46) | Pass |
| 135 | SELECT ordered rows | `DatabaseAndSqlBasics.java` | 3 · [`readStudents()` L55](13-database-jdbc/DatabaseAndSqlBasics.java#L55) | Pass |
| 135 | UPDATE and DELETE selected records | `DatabaseAndSqlBasics.java` | 4 · [`correctAndRemove()` L69](13-database-jdbc/DatabaseAndSqlBasics.java#L69) | Pass |

### 136 · JDBC connection

[JdbcConnection.java](13-database-jdbc/JdbcConnection.java) · 3 examples with output · Q3 · [Notes p. 2](13-database-jdbc/13-database-jdbc-notes.pdf#page=2)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 136 | H2 driver setup with JDK 25 and JDBC URL components | [Notes PDF](13-database-jdbc/13-database-jdbc-notes.pdf#page=2) | Key rules, p. 2 | Pass |
| 136 | Obtain a Connection from DriverManager and close it explicitly | `JdbcConnection.java` | 1 · [`openAndClose()` L38](13-database-jdbc/JdbcConnection.java#L38) | Pass |
| 136 | Close at the end of a resource block | `JdbcConnection.java` | 2 · [`closeAtBlockEnd()` L52](13-database-jdbc/JdbcConnection.java#L52) | Pass |
| 136 | Catch SQLException for a bad URL | `JdbcConnection.java` | 3 · [`reportBadUrl()` L61](13-database-jdbc/JdbcConnection.java#L61) | Pass |

### 137 · PreparedStatement

[PreparedStatementDemo.java](13-database-jdbc/PreparedStatementDemo.java) · 3 examples with output · Q4–5 · [Notes p. 3](13-database-jdbc/13-database-jdbc-notes.pdf#page=3)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 137 | Create a PreparedStatement, bind ? parameters, execute an update and close | `PreparedStatementDemo.java` | 1 · [`addBook()` L35](13-database-jdbc/PreparedStatementDemo.java#L35) | Pass |
| 137 | Rebind both parameters for another execution | `PreparedStatementDemo.java` | 2 · [`addTwoMoreBooks()` L47](13-database-jdbc/PreparedStatementDemo.java#L47) | Pass |
| 137 | Execute a query and close its resources | `PreparedStatementDemo.java` | 3 · [`findTitle()` L63](13-database-jdbc/PreparedStatementDemo.java#L63) | Pass |

### 138 · ResultSet

[ResultSetDemo.java](13-database-jdbc/ResultSetDemo.java) · 3 examples with output · Q6–7 · [Notes p. 4](13-database-jdbc/13-database-jdbc-notes.pdf#page=4)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 138 | Receive a ResultSet, call next(), read integer and text fields and display them | `ResultSetDemo.java` | 1 · [`showOneBook()` L39](13-database-jdbc/ResultSetDemo.java#L39) | Pass |
| 138 | Iterate and display all rows, closing the result automatically | `ResultSetDemo.java` | 2 · [`listBooks()` L56](13-database-jdbc/ResultSetDemo.java#L56) | Pass |
| 138 | Distinguish zero copies from no matching row | `ResultSetDemo.java` | 3 · [`compareAvailability()` L73](13-database-jdbc/ResultSetDemo.java#L73), [`checkAvailability()` L81](13-database-jdbc/ResultSetDemo.java#L81) | Pass |

### 139 · Basic CRUD

[BasicCrud.java](13-database-jdbc/BasicCrud.java) · 4 examples with output · Q8–10 · [Notes p. 5](13-database-jdbc/13-database-jdbc-notes.pdf#page=5)

| ID | Point checked | File | Method or PDF section | Status |
|---|---|---|---|---|
| 139 | Create a student and check the affected row count | `BasicCrud.java` | 1 · [`createStudent()` L37](13-database-jdbc/BasicCrud.java#L37) | Pass |
| 139 | Read by key and check for a match | `BasicCrud.java` | 2 · [`readStudent()` L52](13-database-jdbc/BasicCrud.java#L52) | Pass |
| 139 | Update, check the count and read back | `BasicCrud.java` | 3 · [`updateStudent()` L69](13-database-jdbc/BasicCrud.java#L69) | Pass |
| 139 | Delete, check the count and confirm absence | `BasicCrud.java` | 4 · [`deleteStudent()` L85](13-database-jdbc/BasicCrud.java#L85) | Pass |
