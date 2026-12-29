/*
136. JDBC connection
What - Open and close an H2 database with Java Database Connectivity (JDBC).
Why - A program needs a working connection before it can send SQL.
H2 2.3.232 includes the driver and database. Save the JAR outside the repo at
/private/tmp/learn-java-build/jdbc13/h2-2.3.232.jar
Download from https://repo.maven.apache.org/maven2/com/h2database/h2/2.3.232/h2-2.3.232.jar
The database lives in memory for this run. No server or data files are needed.

Run from 13-database-jdbc with JDK 25 on macOS
build=/private/tmp/learn-java-build/jdbc13
mkdir -p "$build"
javac -d "$build" T02_JdbcConnection.java
java -cp "$build:$build/h2-2.3.232.jar" T02_JdbcConnection
*/

// These imports bring in the JDBC classes and interface from java.sql.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class T02_JdbcConnection {
    // jdbc selects JDBC, h2 identifies the driver, and mem:campus names an in-memory database.
    private static final String URL = "jdbc:h2:mem:campus";

    public static void main(String[] args) {
        try {
            openAndClose();
            closeAtBlockEnd();
        } catch (SQLException error) {
            System.err.println("Connection failed. " + error.getMessage());
            return;
        }
        reportBadUrl();
    }

    // Example 1. DriverManager finds the H2 driver on the runtime classpath.
    static void openAndClose() throws SQLException {
        Connection db = DriverManager.getConnection(URL);
        try {
            System.out.println("Open = " + !db.isClosed());
        } finally {
            db.close(); // Release the connection even if the check fails.
        }
        System.out.println("Closed = " + db.isClosed());
    }
    // Output (JDK 25)
    // Open = true
    // Closed = true

    // Example 2. Use try-with-resources for a short campus database session.
    static void closeAtBlockEnd() throws SQLException {
        try (Connection db = DriverManager.getConnection(URL)) {
            System.out.println("Campus session ready = " + !db.isClosed());
        } // Java calls close() here, including on an exception.
    }
    // Output (JDK 25)
    // Campus session ready = true

    // Example 3. A typing error in a settings file can leave the app without a driver.
    static void reportBadUrl() {
        String wrongUrl = "jdbc:h22:mem:campus";
        try (Connection db = DriverManager.getConnection(wrongUrl)) {
            System.out.println("Unexpected connection open = " + !db.isClosed());
        } catch (SQLException error) {
            // Report the failed setting and the reason that JDBC supplied.
            System.out.println("Check the driver and URL. " + error.getMessage());
        }
    }
    // Output (JDK 25)
    // Check the driver and URL. No suitable driver found for jdbc:h22:mem:campus
}

/*
Common mistakes
The JDK supplies java.sql. The H2 JAR supplies the driver and database engine.
Keep the JAR on the run classpath. Check the URL spelling and close each connection.
H2 discards this in-memory database when its last connection closes.
*/
