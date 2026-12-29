/*
135. Database and SQL basics
What - Use SQL to define a table and add, read, change and remove rows.
Why - Keep student records organized and change only the intended record.
H2 2.3.232 includes the driver and database. Save the JAR outside the repo at
/private/tmp/learn-java-build/jdbc13/h2-2.3.232.jar
Download from https://repo.maven.apache.org/maven2/com/h2database/h2/2.3.232/h2-2.3.232.jar
The database lives in memory for this run. No server or data files are needed.

Run from 13-database-jdbc with JDK 25 on macOS
build=/private/tmp/learn-java-build/jdbc13
mkdir -p "$build"
javac -d "$build" T01_DatabaseAndSqlBasics.java
java -cp "$build:$build/h2-2.3.232.jar" T01_DatabaseAndSqlBasics
*/

// These imports make the JDBC types available by their short names.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class T01_DatabaseAndSqlBasics {
    public static void main(String[] args) throws SQLException {
        // JDBC runs our fixed SQL strings in memory. Topic 136 explains the connection.
        try (Connection db = DriverManager.getConnection("jdbc:h2:mem:school");
             Statement sql = db.createStatement()) {
            createTable(sql);
            addStudents(sql);
            readStudents(sql);
            correctAndRemove(sql);
        }
    }

    // Example 1. A table groups related rows. Each named column holds one kind of value.
    static void createTable(Statement sql) throws SQLException {
        // A primary key identifies one row. Its value must be unique and cannot be null.
        sql.executeUpdate("CREATE TABLE students (id INT PRIMARY KEY, name VARCHAR(40))");
        System.out.println("Created students with columns id and name");
    }
    // Output (JDK 25)
    // Created students with columns id and name

    // Example 2. Each pair of values makes one row. SQL text goes in single quotes.
    static void addStudents(Statement sql) throws SQLException {
        int added = sql.executeUpdate(
                "INSERT INTO students (id, name) VALUES (2, 'Mina'), (1, 'Rafi')");
        System.out.println("Rows added = " + added);
    }
    // Output (JDK 25)
    // Rows added = 2

    // Example 3. SELECT chooses columns. ORDER BY puts the smaller id first.
    static void readStudents(Statement sql) throws SQLException {
        String query = "SELECT id, name FROM students ORDER BY id";
        try (ResultSet rows = sql.executeQuery(query)) {
            // Topic 138 explains how next() moves to each row.
            while (rows.next()) {
                System.out.println(rows.getInt("id") + " " + rows.getString("name"));
            }
        }
    }
    // Output (JDK 25)
    // 1 Rafi
    // 2 Mina

    // Example 4. Correct a spelling and remove a withdrawn student.
    static void correctAndRemove(Statement sql) throws SQLException {
        // WHERE limits each change to the row with the given key.
        int corrected = sql.executeUpdate("UPDATE students SET name = 'Meena' WHERE id = 2");
        int removed = sql.executeUpdate("DELETE FROM students WHERE id = 1");
        System.out.println("Corrected = " + corrected + ", removed = " + removed);
        readStudents(sql);
    }
    // Output (JDK 25)
    // Corrected = 1, removed = 1
    // 2 Meena
}

/*
Common mistakes
Reusing an id breaks the primary key rule. Match the values to the column order.
Leaving out WHERE in an UPDATE or DELETE affects every row in the table.
*/
