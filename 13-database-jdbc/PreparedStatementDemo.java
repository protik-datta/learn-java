/*
137. PreparedStatement
What - Prepare SQL, bind values and execute changes or queries.
Why - Keep values separate from SQL so names with punctuation work correctly.
Use the H2 2.3.232 JAR from topic 136. This run keeps all rows in memory.

Run from 13-database-jdbc with JDK 25 on macOS
build=/private/tmp/learn-java-build/jdbc13
mkdir -p "$build"
javac -d "$build" PreparedStatementDemo.java
java -cp "$build:$build/h2-2.3.232.jar" PreparedStatementDemo
*/

// java.sql supplies the types used to connect, prepare SQL and read results.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PreparedStatementDemo {
    public static void main(String[] args) throws SQLException {
        try (Connection db = DriverManager.getConnection("jdbc:h2:mem:shop")) {
            try (PreparedStatement setup = db.prepareStatement(
                    "CREATE TABLE books (id INT PRIMARY KEY, title VARCHAR(60))")) {
                setup.executeUpdate();
            }
            addBook(db);
            addTwoMoreBooks(db);
            findTitle(db);
        }
    }

    // Example 1. Prepare the SQL first. Bind values in place of the question marks.
    static void addBook(Connection db) throws SQLException {
        String sql = "INSERT INTO books (id, title) VALUES (?, ?)";
        try (PreparedStatement add = db.prepareStatement(sql)) {
            add.setInt(1, 10); // Parameter positions start at 1.
            add.setString(2, "A Reader's Guide"); // The apostrophe stays part of the title.
            System.out.println("Books added = " + add.executeUpdate());
        } // The statement closes here. The connection stays open.
    }
    // Output (JDK 25)
    // Books added = 1

    // Example 2. Reuse one statement. Bind both values again for the new book.
    static void addTwoMoreBooks(Connection db) throws SQLException {
        String sql = "INSERT INTO books (id, title) VALUES (?, ?)";
        try (PreparedStatement add = db.prepareStatement(sql)) {
            add.setInt(1, 11);
            add.setString(2, "Java Lab");
            int count = add.executeUpdate();
            add.setInt(1, 12);
            add.setString(2, "SQL Basics");
            count += add.executeUpdate();
            System.out.println("More books added = " + count);
        }
    }
    // Output (JDK 25)
    // More books added = 2

    // Example 3. Look up a title by its id. A query returns rows.
    static void findTitle(Connection db) throws SQLException {
        String sql = "SELECT title FROM books WHERE id = ?";
        try (PreparedStatement find = db.prepareStatement(sql)) {
            find.setInt(1, 10);
            try (ResultSet rows = find.executeQuery()) {
                if (rows.next()) {
                    System.out.println("Found " + rows.getString("title"));
                }
            }
        }
    }
    // Output (JDK 25)
    // Found A Reader's Guide
}

/*
Common mistakes
Use ? without quotes for a value. Do not join user input into SQL text.
Bind every parameter before running. Use executeQuery() for SELECT and
executeUpdate() for INSERT, UPDATE or DELETE. Close the statement after use.
*/
