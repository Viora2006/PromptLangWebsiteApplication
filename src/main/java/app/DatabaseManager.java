package app;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseManager {                   // port 5432, might change in future
    private static final String URL = "jdbc:postgresql://localhost:5432/PromptLangDatabase";
    private static final String USER = System.getenv("DB_USER");// my username
    private static final String PASSWORD = System.getenv("DB_PASSWORD");//password

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    public static void insertData(int user_id ,String prompt
        ,String code_response ,String explanation_response, Connection connection){
             String sql =
        "INSERT INTO chats(user_id, prompt, code_response, explanation_response) VALUES (?, ?, ?, ?)";
       try(PreparedStatement stmt = connection.prepareStatement(sql)){
        stmt.setInt(1, user_id);
        stmt.setString(2, prompt);
        stmt.setString(3, code_response);
        stmt.setString(4, explanation_response);
        stmt.executeUpdate();

       }

       catch (SQLException e){
        e.printStackTrace();
       }
            
        

    }
    public static int getUser_Id(String username){
        String sql = "SELECT id FROM users WHERE username = ?";
        try (Connection connection = DatabaseManager.getConnection();
            PreparedStatement stmt = connection.prepareStatement(sql) ) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            

            if (rs.next()){ //postgres sql begins on row 0 so we move cursor
            return rs.getInt("id");
            }
            rs.close();
        
        }

        catch (SQLException e){
            e.printStackTrace();
        }
        return -1;
    }


    
}
