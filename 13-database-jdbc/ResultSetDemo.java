/*
138. ResultSet
What - Move through query results and read integer and text columns.
Why - A lookup might return one row, many rows or no rows.
Use the H2 2.3.232 JAR from topic 136. This run keeps all rows in memory.

Run from 13-database-jdbc with JDK 25 on macOS
build=/private/tmp/learn-java-build/jdbc13
mkdir -p "$build"
javac -d "$build" ResultSetDemo.java
java -cp "$build:$build/h2-2.3.232.jar" ResultSetDemo
*/

// These JDBC imports let us use short names for database resources and errors.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResultSetDemo {
    public static void main(String[] args) throws SQLException {
        try (Connection db = DriverManager.getConnection("jdbc:h2:mem:library")) {
            try (PreparedStatement setup = db.prepareStatement(
                    "CREATE TABLE books (id INT PRIMARY KEY, title VARCHAR(60), copies INT)")) {
                setup.executeUpdate();
            }
            try (PreparedStatement seed = db.prepareStatement(
                    "INSERT INTO books VALUES (4, 'Poems', 0), (2, 'Maps', 3), (8, 'Birds', 1)")) {
                seed.executeUpdate();
            }
            showOneBook(db);
            listBooks(db);
            compareAvailability(db);
        }
    }

    // Example 1. The result starts before the first row. An id has at most one match.
    static void showOneBook(Connection db) throws SQLException {
        String sql = "SELECT id, title FROM books WHERE id = ?";
        try (PreparedStatement find = db.prepareStatement(sql)) {
            find.setInt(1, 2);
            try (ResultSet rows = find.executeQuery()) {
                if (rows.next()) {
                    int id = rows.getInt("id");
                    String title = rows.getString("title");
                    System.out.println(id + " " + title);
                }
            } // Close the result before closing the statement.
        }
    }
    // Output (JDK 25)
    // 2 Maps

    // Example 2. Each successful next() makes a new row current.
    static void listBooks(Connection db) throws SQLException {
        String sql = "SELECT title, copies FROM books ORDER BY id";
        try (PreparedStatement list = db.prepareStatement(sql);
             ResultSet rows = list.executeQuery()) {
            while (rows.next()) {
                String title = rows.getString("title");
                int copies = rows.getInt("copies");
                System.out.println(title + " copies = " + copies);
            }
        } // Java closes rows first, then list.
    }
    // Output (JDK 25)
    // Maps copies = 3
    // Poems copies = 0
    // Birds copies = 1

    // Example 3. A book with zero copies still has a row. An unknown id has none.
    static void compareAvailability(Connection db) throws SQLException {
        checkAvailability(db, 4);
        checkAvailability(db, 9);
    }
    // Output (JDK 25)
    // Book 4 available = false
    // Unknown book 9

    static void checkAvailability(Connection db, int id) throws SQLException {
        String sql = "SELECT copies FROM books WHERE id = ?";
        try (PreparedStatement find = db.prepareStatement(sql)) {
            find.setInt(1, id);
            try (ResultSet rows = find.executeQuery()) {
                if (rows.next()) {
                    System.out.println("Book " + id + " available = " + (rows.getInt("copies") > 0));
                } else {
                    System.out.println("Unknown book " + id);
                }
            }
        }
    }
}

/*
Common mistakes
Read fields only after next() returns true. Calling next() twice can skip a row.
Choose a getter that fits the column type. Use a column selected by the query.
*/
