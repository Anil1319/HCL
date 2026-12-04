
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

    public class DatabaseConnection {

        public static void main(String[] args) {

            String url = "jdbc:mysql://localhost:3306/student_db";
            String username = "root";
            String password = "Lakshmi@19";

            try {

                // Establish connection
                Connection con = DriverManager.getConnection(
                        url, username, password);

                System.out.println("Database Connected Successfully!");

                // Create statement
                Statement stmt = con.createStatement();

                // SQL query
                String query = "SELECT * FROM students";

                // Execute query
                ResultSet rs = stmt.executeQuery(query);

                // Fetch and display records
                while (rs.next()) {

                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Email: " + rs.getString("email"));

                    System.out.println("----------------------");
                }

                System.out.println("Data fetched successfully!");

                // Close resources
                rs.close();
                stmt.close();
                con.close();

            } catch (Exception e) {

                System.out.println("Database Connection Failed!");
                e.printStackTrace();

            }
        }
    }
