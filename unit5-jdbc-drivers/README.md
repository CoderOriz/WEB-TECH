# Unit 5: Demonstrate Different Types of JDBC Drivers

## Aim
To write a Java program demonstrating the 4 types of JDBC drivers and how connections are established with each.

## Theory (Key Points)
- **JDBC (Java Database Connectivity):** Standard Java API (`java.sql.*`) to connect and execute queries against relational databases.
- **4 Types of JDBC Drivers:**
  1. **Type 1 (JDBC-ODBC Bridge):** Translates JDBC calls to ODBC calls. Platform-dependent; removed in Java 8.
  2. **Type 2 (Native-API Driver):** Converts JDBC calls to database-specific native C/C++ client API calls. Faster than Type 1, still platform-dependent.
  3. **Type 3 (Network Protocol Driver):** Sends JDBC calls to a middleware server, which translates them to DB-specific protocol. Pure Java on client.
  4. **Type 4 (Thin / Pure Java Driver):** Directly converts JDBC calls to the vendor's network protocol in 100% pure Java. Platform-independent and fastest (industry standard).

## Procedure
1. Import `java.sql.*`.
2. Load the driver class with `Class.forName(driverName)`.
3. Open a connection using `DriverManager.getConnection(url, user, pass)`.
4. Execute a query via `Statement` and read results from `ResultSet`.
5. Compile and run (include the vendor JAR, e.g., `mysql-connector-j.jar`, on the classpath for Type 4):
   ```bash
   javac JdbcDriversDemo.java
   java -cp ".;mysql-connector-j.jar" JdbcDriversDemo
   ```

## Example
- **Type 4 URL:** `jdbc:mysql://localhost:3306/testdb` with driver `com.mysql.cj.jdbc.Driver` executes `SELECT 1` and prints `Connected! Test query result: 1`.
- **Drivers without local DB/native libs** gracefully report the missing driver/DB exception.

## Conclusion
All four JDBC driver types were demonstrated, highlighting how Type 4 (Thin Driver) provides pure-Java, direct database connectivity.
