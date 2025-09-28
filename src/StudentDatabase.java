import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages all database operations for students.
 */
public class StudentDatabase {

    private static final String DB_URL = "jdbc:sqlite:hostel_students.db";

    /**
     * Creates the SQLite database and the 'students' table if they don't exist.
     * Now includes a 'is_allocated' column for future use.
     */
    public static void createNewDatabase() {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            if (conn != null) {
                Statement stmt = conn.createStatement();
                String sql = "CREATE TABLE IF NOT EXISTS students ("
                        + " studentId TEXT PRIMARY KEY NOT NULL,"
                        + " name TEXT NOT NULL,"
                        + " password TEXT NOT NULL,"
                        + " dob TEXT NOT NULL,"
                        + " username TEXT UNIQUE NOT NULL,"
                        + " rollNo INTEGER NOT NULL,"
                        + " course TEXT NOT NULL,"
                        + " year INTEGER NOT NULL,"
                        + " distance REAL NOT NULL,"
                        + " percentile REAL NOT NULL,"
                        + " phoneNo TEXT NOT NULL,"
                        + " address TEXT NOT NULL,"
                        + " marks REAL NOT NULL,"
                        + " is_allocated INTEGER NOT NULL DEFAULT 0" // <-- ADDED COLUMN FOR FUTURE USE
                        + ");";
                stmt.execute(sql);
            }
        } catch (SQLException e) {
            System.out.println("Database creation error: " + e.getMessage());
        }
    }

    /**
     * Registers a new student by inserting a student object into the database.
     * (This method does not use the 'is_allocated' column)
     */
    public boolean registerStudent(student studentObj) {
        String sql = "INSERT INTO students(studentId, name, password, dob, username, rollNo, course, year, distance, percentile, phoneNo, address, marks) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, studentObj.getStudent_id());
            pstmt.setString(2, studentObj.getStudent_name());
            pstmt.setString(3, studentObj.getPassword());
            pstmt.setString(4, studentObj.getDOB());
            pstmt.setString(5, studentObj.getUsername());
            pstmt.setInt(6, studentObj.getRoll_no());
            pstmt.setString(7, studentObj.getCourse());
            pstmt.setInt(8, studentObj.getYear());
            pstmt.setDouble(9, studentObj.getDistance());
            pstmt.setDouble(10, studentObj.getPercentile());
            pstmt.setString(11, studentObj.getPhone_no());
            pstmt.setString(12, studentObj.getAddress());
            pstmt.setDouble(13, studentObj.markson100());
            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("SQL Error: " + e.getMessage());
            return false;
        }
    }
    
    // This method is available for future use when you decide to implement allocation logic
    public boolean updateAllocationStatus(String studentId, boolean isAllocated) {
        String sql = "UPDATE students SET is_allocated = ? WHERE studentId = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, isAllocated ? 1 : 0);
            pstmt.setString(2, studentId);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error updating allocation status: " + e.getMessage());
            return false;
        }
    }
    
    public boolean clearAllStudents() {
        String sql = "DELETE FROM students";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            
            stmt.executeUpdate(sql);
            return true; // Success

        } catch (SQLException e) {
            System.err.println("Error clearing students table: " + e.getMessage());
            return false; // Failed
        }
    }
    
    /**
     * Retrieves all student records from the database.
     * (This method does not use the 'is_allocated' column)
     */
    public List<student> getAllStudents() {
        String sql = "SELECT * FROM students ORDER BY marks DESC";
        List<student> studentList = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                student s = new student(
                    rs.getString("name"),
                    rs.getString("studentId"),
                    rs.getInt("rollNo"),
                    rs.getString("phoneNo"),
                    rs.getDouble("distance"),
                    rs.getDouble("percentile"),
                    rs.getString("course"),
                    rs.getInt("year"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("dob"),
                    rs.getString("address")
                );
                studentList.add(s);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching students: " + e.getMessage());
        }
        return studentList;
    }
}