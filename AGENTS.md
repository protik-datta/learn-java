# CSE110 working rules

## Scope and order
- Use [CSE110-CHECKLIST.md](CSE110-CHECKLIST.md) for approved scope, numbering, and coverage. Read only the requested folder's section and relevant review items. Use [PROMPTS.md](PROMPTS.md) to start a phase in a fresh thread.
- Work on one authorized folder per turn. For `next`, use the first incomplete folder in order. A folder is complete when every listed topic file, `Practice.java`, `Solutions.java`, and the notes PDF exist and pass verification.
- Leave finished folders alone unless the new code depends on them or the prompt asks for an upgrade. Reopen the full EWU outline only for the final audit or to resolve a specific ambiguity. Ask before deleting or overwriting existing work.
- Teach the approved topics in order. Cover every point named in each lesson. Keep supporting syntax to one line when it must appear early. Use short, plain English. Explain package or import syntax in one line where first used.

## Folder contents
- One `Name.java` per lesson without a number prefix, `Practice.java`, `Solutions.java` with matching easy-to-medium question numbers, and one `<folder>-notes.pdf`.

## Topic files (phases 01–13)
- Header: topic, what, why, and how to run.
- 3–4 examples per file, from simple to real-life. Each example shows a different point of the lesson. Do not add filler examples.
- One public class matching the filename, with `main` calling a clearly named method per example. Append `Demo` to the class name and filename stem if the name would clash with a Java or JavaFX type, a Java keyword, or another class in the folder. Give other top-level classes a topic prefix so names never clash within a folder.
- Explain important lines with brief comments.
- Put each example's captured output in a comment directly below that example, taken from a real run.
- End with a common-mistakes comment. Show compile errors only as commented-out code.
- For input programs, state the sample input used. For thread programs, say when output order can differ between runs.

## Notes PDF
- Seven sections per topic, and only these: Definition, Why, Key rules, Syntax, Small example with output, Common mistakes, Likely exam questions.

## Mini project (phase 14)
- Follow the checklist's design. The 3–4 example rule does not apply.

## Verification
- Use an actual JDK 25 compiler and runtime; check `java -version` and `javac -version` first. A different JDK with `-source 25` is not a substitute. If JDK 25 or JavaFX 25 is missing, say so and stop before claiming verification.
- Reuse the PDF generator and verifier under `/private/tmp/learn-java-build` when available; recreate them if missing.
- Keep tools, dependencies, compiled files, and test data outside the repo.
- Compile and run each program, compare outputs with the comments, and rerun only affected fixes. Open and inspect all PDF pages once and recheck changed pages only.
- Never claim an untested result. State JavaFX or JDBC setup and testing limitations.

## Reporting
- Write directly to files. Do not restate the plan, checklist, code, or PDF in chat. Report coverage, verification, and limitations in at most six lines. Stop and wait for `next`. The final audit may use a coverage table.
