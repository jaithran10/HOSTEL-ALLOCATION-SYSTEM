import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages all database operations for the student_allocation table.
 */
public class AllocationDatabase {

    private static final String DB_URL = "jdbc:sqlite:allocations.db";

    public AllocationDatabase() {
        String createAllocTableSQL = "CREATE TABLE IF NOT EXISTS student_allocation (" +
                                     "studentid TEXT PRIMARY KEY, " +
                                     "name TEXT NOT NULL, " +
                                     "room_no TEXT NOT NULL, " +
                                     "room_id TEXT NOT NULL, " +
                                     "FOREIGN KEY(studentid) REFERENCES students(studentid)" +
                                     ");";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(createAllocTableSQL);
        } catch (SQLException e) {
            System.err.println("Error creating allocation table: " + e.getMessage());
        }
    }

    /**
     * Creates a new allocation record for a student.
     */
    public boolean createAllocation(String studentId, String studentName, String roomId, String roomNo) {
        String insertSql = "INSERT INTO student_allocation(studentid, name, room_id, room_no) VALUES(?,?,?,?)";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
            pstmt.setString(1, studentId);
            pstmt.setString(2, studentName);
            pstmt.setString(3, roomId);
            pstmt.setString(4, roomNo);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error creating allocation record: " + e.getMessage());
            return false;
        }
    }

    /**
     * Checks if a student has already been allocated a room.
     */
    public boolean isStudentAllocated(String studentId) {
        String sql = "SELECT COUNT(*) FROM student_allocation WHERE studentid = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, studentId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error checking allocation status: " + e.getMessage());
        }
        return false;
    }

    public boolean deleteAllocationByRoomId(String roomId) {
        String sql = "DELETE FROM student_allocation WHERE room_id = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, roomId);
            pstmt.executeUpdate();
            return true; // Return true whether a row was deleted or not

        } catch (SQLException e) {
            System.err.println("Error deleting allocation by room ID: " + e.getMessage());
            return false; // Return false only if a database error occurs
        }
    }
    
    public boolean clearAllAllocations() {
        // The DELETE command without a WHERE clause deletes all rows.
        String sql = "DELETE FROM student_allocation";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            
            stmt.executeUpdate(sql);
            return true; // Success

        } catch (SQLException e) {
            System.err.println("Error clearing allocation table: " + e.getMessage());
            return false; // Failed
        }
    }
    
    /**
     * Fetches all allocation records.
     * Each record is returned as a simple String array for display purposes.
     */
    public List<String[]> getAllAllocations() {
        List<String[]> allocations = new ArrayList<>();
        String sql = "SELECT * FROM student_allocation";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                allocations.add(new String[]{
                    rs.getString("studentid"),
                    rs.getString("name"),
                    rs.getString("room_id"),
                    rs.getString("room_no")
                });
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all allocations: " + e.getMessage());
        }
        return allocations;
    }
}