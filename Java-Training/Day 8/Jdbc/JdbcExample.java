import java.sql.*;

public class JdbcExample {

    public static void main(String[] args) {

        String dbUrl = "jdbc:postgresql://localhost:5432/demo";
        String username = "postgres";
        String password = "your_password";

        int studentId = 10;
        String studentName = "Ravi";
        int studentMarks = 85;

        String insertQuery = "INSERT INTO student VALUES (?, ?, ?)";

        Connection connection = null;
        PreparedStatement pstmt = null;

        try {
            // Load driver
            Class.forName("org.postgresql.Driver");

            // Establish connection
            connection = DriverManager.getConnection(dbUrl, username, password);
            System.out.println("Database Connected Successfully");

            // Prepare statement
            pstmt = connection.prepareStatement(insertQuery);
            pstmt.setInt(1, studentId);
            pstmt.setString(2, studentName);
            pstmt.setInt(3, studentMarks);

            // Execute query
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " record inserted.");

        } catch (Exception e) {
            System.out.println("Database Error Occurred");
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (connection != null) connection.close();
                System.out.println("Database Connection Closed");
            } catch (SQLException e) {
                System.out.println("Error closing connection");
            }
        }
    }
}