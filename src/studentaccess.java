
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class studentaccess{
    private StudentDatabase database;

    private static final String DB_URL = "jdbc:sqlite:hostel_students.db";

    boolean errorchecker=false;
    String studentid="";

    public boolean validate(String username,String passwordreceived) {
        String sql = "SELECT * FROM students WHERE username = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1,  username ); // Wraps username with '%' for partial search
            ResultSet rs = pstmt.executeQuery();

            if(rs.next()) {
                String password=rs.getString("password");
                studentid=rs.getString("studentId");
                errorchecker= true ;
                return passwordreceived.equals(password); 
            }
    
        }
        catch(SQLException e)
        {
              System.err.println("Database error during validation: " + e.getMessage());
              return false;
        }
        return false;
    }

}