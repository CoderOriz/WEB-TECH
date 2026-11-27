import java.sql.*;

public class JdbcDriversDemo {
    static void tryConnect(String type, String driver, String url, String user, String pass) {
        System.out.println("\n--- " + type + " ---");
        try {
            Class.forName(driver);
            try (Connection con = DriverManager.getConnection(url, user, pass);
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT 1")) {
                if (rs.next()) System.out.println("Connected! Test query result: " + rs.getInt(1));
            }
        } catch (Exception e) {
            System.out.println("Driver/DB not configured in env: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Type 1: JDBC-ODBC Bridge (removed in Java 8+)
        tryConnect("Type 1 (JDBC-ODBC Bridge)", "sun.jdbc.odbc.JdbcOdbcDriver", "jdbc:odbc:MyDSN", "", "");

        // Type 2: Native-API / Partly Java Driver (e.g., Oracle OCI)
        tryConnect("Type 2 (Native-API Driver)", "oracle.jdbc.driver.OracleDriver", "jdbc:oracle:oci:@xe", "system", "password");

        // Type 3: Network Protocol / Middleware Driver (e.g., IDS / WebLogic)
        tryConnect("Type 3 (Network Protocol Driver)", "ids.sql.IDSDriver", "jdbc:ids://localhost:12/conn?dsn=MyDSN", "user", "pass");

        // Type 4: Thin / Pure Java Driver (e.g., MySQL Connector/J)
        tryConnect("Type 4 (Thin / Pure Java Driver)", "com.mysql.cj.jdbc.Driver", "jdbc:mysql://localhost:3306/testdb", "root", "root");
    }
}
