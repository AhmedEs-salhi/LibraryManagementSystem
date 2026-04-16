package LibraryManagementSystem.src;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class DataBaseConnection {
    public static void main(String[] args)
    {
        String sqlQuery = "SELECT title FROM magazine WHERE id=1024";
        String url = "jdbc:mysql://localhost:3306/LibraryManagementSystemDataBase";
        String username = "ahmed";
        String password = "ahmedessalhi10";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sqlQuery);
            resultSet.next();
            System.out.println(resultSet.getString(1));
            connection.close();
        } catch (SQLException err) {
            System.out.println("[SQL Exception] " + err.getMessage());
        } catch (ClassNotFoundException err) {
            System.out.println("[Class Not Found Exception] " + err.getMessage());
        }
    }
}
