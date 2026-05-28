package app;
import at.favre.lib.crypto.bcrypt.BCrypt;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;


final class PasswordHelper {
    
public Credentials verifyUser(String username, String password) {
    Credentials credentials = new Credentials();

    String sql = "SELECT id, password_hash FROM users WHERE username = ?";

    try (
        Connection connection = DatabaseManager.getConnection();
        PreparedStatement stmt = connection.prepareStatement(sql)
    ) {
        stmt.setString(1, username);

        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                String storedHash = rs.getString("password_hash");

                BCrypt.Result result = BCrypt.verifyer()
                        .verify(password.toCharArray(), storedHash);

                if (result.verified) {
                    credentials.setuser_id(rs.getInt("id"));
                    credentials.setLoginValidTrue();
                }
            }
           
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return credentials;
}

public boolean checkForDuplicatedUsername(String username){
        String sql = "SELECT 1 FROM users WHERE username = ?";

    try (
        Connection connection = DatabaseManager.getConnection();
        PreparedStatement stmt = connection.prepareStatement(sql);
    ) {
        stmt.setString(1, username); //first ? placeholder

     try( ResultSet rs = stmt.executeQuery()){

        return rs.next(); //if exists = true
     }

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }

}

public boolean createAccount(String username, String password) {

    String sql =
        "INSERT INTO users(username, password_hash) VALUES (?, ?)";

    try (
        Connection connection = DatabaseManager.getConnection();

        PreparedStatement stmt =
            connection.prepareStatement(sql);
    ) {

        String hashedPassword =
            PasswordHelper.hashPassword(password);

        stmt.setString(1, username);
        stmt.setString(2, hashedPassword);

        stmt.executeUpdate();

        return true;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}




 public static String hashPassword(String password) {
        return BCrypt.withDefaults()
                .hashToString(12, password.toCharArray());
 }

 


}
