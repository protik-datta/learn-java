/*
139. Basic CRUD
What - Create, read, update and delete a student record.
Why - Check each change before telling the user it worked.
Use the H2 2.3.232 JAR from topic 136. This run keeps all rows in memory.

Run from 13-database-jdbc with JDK 25 on macOS
build=/private/tmp/learn-java-build/jdbc13
mkdir -p "$build"
javac -d "$build" T05_BasicCrud.java
java -cp "$build:$build/h2-2.3.232.jar" T05_BasicCrud
*/

// java.sql provides the JDBC types for this student register.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class T05_BasicCrud {
    public static void main(String[] args) throws SQLException {
        try (Connection db = DriverManager.getConnection("jdbc:h2:mem:register")) {
            // The table must exist before we create a student record.
            try (PreparedStatement setup = db.prepareStatement(
                    "CREATE TABLE students (id INT PRIMARY KEY, name VARCHAR(40))")) {
                setup.executeUpdate();
            }
            createStudent(db, 7, "Sara");
            readStudent(db, 7);
            updateStudent(db, 7, "Sarah");
            deleteStudent(db, 7);
        }
    }

    // Example 1. Create a record. One new student should affect exactly one row.
    static void createStudent(Connection db, int id, String name) throws SQLException {
        String sql = "INSERT INTO students (id, name) VALUES (?, ?)";
        try (PreparedStatement add = db.prepareStatement(sql)) {
            add.setInt(1, id);
            add.setString(2, name);
            if (add.executeUpdate() != 1) {
                throw new SQLException("Expected one new student");
            }
            System.out.println("Created student " + id);
        }
    }
    // Output (JDK 25)
    // Created student 7

    // Example 2. Read the record by its unique id. Check for a match before reading.
    static void readStudent(Connection db, int id) throws SQLException {
        String sql = "SELECT name FROM students WHERE id = ?";
        try (PreparedStatement find = db.prepareStatement(sql)) {
            find.setInt(1, id);
            try (ResultSet rows = find.executeQuery()) {
                if (rows.next()) {
                    System.out.println(id + " " + rows.getString("name"));
                } else {
                    System.out.println("No student with id " + id);
                }
            }
        }
    }
    // Output (JDK 25)
    // 7 Sara

    // Example 3. Correct a name and read it back.
    static void updateStudent(Connection db, int id, String name) throws SQLException {
        String sql = "UPDATE students SET name = ? WHERE id = ?";
        try (PreparedStatement edit = db.prepareStatement(sql)) {
            edit.setString(1, name); // The new name comes first in this SQL.
            edit.setInt(2, id);
            if (edit.executeUpdate() != 1) {
                System.out.println("No student updated for id " + id);
                return;
            }
        }
        readStudent(db, id);
    }
    // Output (JDK 25)
    // 7 Sarah

    // Example 4. Remove a withdrawn student and check the register again.
    static void deleteStudent(Connection db, int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement remove = db.prepareStatement(sql)) {
            remove.setInt(1, id);
            if (remove.executeUpdate() != 1) {
                System.out.println("No student deleted for id " + id);
                return;
            }
            System.out.println("Deleted student " + id);
        }
        readStudent(db, id);
    }
    // Output (JDK 25)
    // Deleted student 7
    // No student with id 7
}

/*
Common mistakes
CREATE TABLE defines the table. INSERT creates a record inside it.
Use the key in WHERE. Check the row count before reporting a successful change.
*/
