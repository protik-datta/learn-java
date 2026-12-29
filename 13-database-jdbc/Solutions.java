/*
Solutions for topics 135-139
What - Run the ten club exercises in one session.
Why - See how each change affects later queries.
Use the H2 2.3.232 JAR from topic 136. This run keeps all rows in memory.

Run from 13-database-jdbc with JDK 25 on macOS
build=/private/tmp/learn-java-build/jdbc13
mkdir -p "$build"
javac -d "$build" Solutions.java
java -cp "$build:$build/h2-2.3.232.jar" Solutions
*/

// java.sql supplies JDBC connections, prepared statements, results and exceptions.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Solutions {
    public static void main(String[] args) throws SQLException {
        question1();
        // Use the same connection so each question can see earlier changes.
        try (Connection db = DriverManager.getConnection("jdbc:h2:mem:club")) {
            question2(db);
            question3(db);
            question4(db);
            question5(db);
            question6(db);
            question7(db);
            question8(db);
            question9(db);
            question10(db);
        }
    }

    static void question1() {
        System.out.println("Question 1 - Table design");
        System.out.println("Table = members. Columns = id, name, points.");
        System.out.println("One row represents one member. The primary key is id.");
    }
    // Output (JDK 25)
    // Question 1 - Table design
    // Table = members. Columns = id, name, points.
    // One row represents one member. The primary key is id.

    static void question2(Connection db) throws SQLException {
        System.out.println("Question 2 - Create the table");
        String sql = "CREATE TABLE members (id INT PRIMARY KEY, name VARCHAR(40), points INT)";
        try (PreparedStatement create = db.prepareStatement(sql)) {
            create.executeUpdate();
            System.out.println("Created members");
        }
    }
    // Output (JDK 25)
    // Question 2 - Create the table
    // Created members

    static void question3(Connection db) throws SQLException {
        System.out.println("Question 3 - Check the connection");
        System.out.println("Club connection open = " + !db.isClosed());
        // main closes db after question 10.
    }
    // Output (JDK 25)
    // Question 3 - Check the connection
    // Club connection open = true

    static void question4(Connection db) throws SQLException {
        System.out.println("Question 4 - Add a member");
        int count = addMember(db, 1, "Rina", 8);
        System.out.println("Added = " + count);
    }
    // Output (JDK 25)
    // Question 4 - Add a member
    // Added = 1

    static int addMember(Connection db, int id, String name, int points) throws SQLException {
        String sql = "INSERT INTO members (id, name, points) VALUES (?, ?, ?)";
        try (PreparedStatement add = db.prepareStatement(sql)) {
            add.setInt(1, id);
            add.setString(2, name);
            add.setInt(3, points);
            return add.executeUpdate();
        }
    }

    static void question5(Connection db) throws SQLException {
        System.out.println("Question 5 - Bind a name with an apostrophe");
        System.out.println("Added = " + addMember(db, 2, "O'Neil", 12));
    }
    // Output (JDK 25)
    // Question 5 - Bind a name with an apostrophe
    // Added = 1

    static void question6(Connection db) throws SQLException {
        System.out.println("Question 6 - List members");
        String sql = "SELECT id, name, points FROM members ORDER BY id";
        try (PreparedStatement list = db.prepareStatement(sql);
             ResultSet rows = list.executeQuery()) {
            while (rows.next()) {
                System.out.println(rows.getInt("id") + " " + rows.getString("name")
                        + " " + rows.getInt("points"));
            }
        }
    }
    // Output (JDK 25)
    // Question 6 - List members
    // 1 Rina 8
    // 2 O'Neil 12

    static void question7(Connection db) throws SQLException {
        System.out.println("Question 7 - Find two ids");
        showPoints(db, 2);
        showPoints(db, 9);
    }
    // Output (JDK 25)
    // Question 7 - Find two ids
    // O'Neil points = 12
    // Missing member 9

    static void showPoints(Connection db, int id) throws SQLException {
        String sql = "SELECT name, points FROM members WHERE id = ?";
        try (PreparedStatement find = db.prepareStatement(sql)) {
            find.setInt(1, id);
            try (ResultSet rows = find.executeQuery()) {
                if (rows.next()) {
                    System.out.println(rows.getString("name") + " points = " + rows.getInt("points"));
                } else {
                    System.out.println("Missing member " + id);
                }
            }
        }
    }

    static void question8(Connection db) throws SQLException {
        System.out.println("Question 8 - Change points");
        if (setPoints(db, 1, 15) == 1) {
            showPoints(db, 1);
        } else {
            System.out.println("No member updated");
        }
    }
    // Output (JDK 25)
    // Question 8 - Change points
    // Rina points = 15

    static int setPoints(Connection db, int id, int points) throws SQLException {
        String sql = "UPDATE members SET points = ? WHERE id = ?";
        try (PreparedStatement edit = db.prepareStatement(sql)) {
            edit.setInt(1, points);
            edit.setInt(2, id);
            return edit.executeUpdate();
        }
    }

    static void question9(Connection db) throws SQLException {
        System.out.println("Question 9 - Delete twice");
        System.out.println("First delete = " + removeMember(db, 2));
        System.out.println("Second delete = " + removeMember(db, 2));
        System.out.println("The first delete removed the only row with id 2.");
    }
    // Output (JDK 25)
    // Question 9 - Delete twice
    // First delete = 1
    // Second delete = 0
    // The first delete removed the only row with id 2.

    static int removeMember(Connection db, int id) throws SQLException {
        try (PreparedStatement remove = db.prepareStatement("DELETE FROM members WHERE id = ?")) {
            remove.setInt(1, id);
            return remove.executeUpdate();
        }
    }

    static void question10(Connection db) throws SQLException {
        System.out.println("Question 10 - Guest record");
        if (addMember(db, 3, "Arif", 0) != 1) {
            throw new SQLException("Could not add guest");
        }
        showPoints(db, 3);
        if (setPoints(db, 3, 5) != 1) {
            throw new SQLException("Could not change guest points");
        }
        showPoints(db, 3);
        if (removeMember(db, 3) != 1) {
            throw new SQLException("Could not remove guest");
        }
        showPoints(db, 3);
        showPoints(db, 1); // Confirm the regular member is still there.
    }
    // Output (JDK 25)
    // Question 10 - Guest record
    // Arif points = 0
    // Arif points = 5
    // Missing member 3
    // Rina points = 15
}
