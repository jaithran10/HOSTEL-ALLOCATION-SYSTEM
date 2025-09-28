import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Database {

    private static final String DB_URL = "jdbc:sqlite:hostel.db";

    /**
     * Constructor: Initializes the database and creates the necessary tables.
     */
    public Database() {
        createRoomsTable();
    }

    // Establishes a connection to the database.
    private Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    // Creates the 'rooms' table if it doesn't already exist.
    private void createRoomsTable() {
        // Using a text block for better readability
        String sql = """
            CREATE TABLE IF NOT EXISTS rooms (
                room_id TEXT PRIMARY KEY,
                hostel_id TEXT NOT NULL,
                room_no INTEGER NOT NULL,
                room_space INTEGER NOT NULL
            );
        """;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            // In a real app, use a proper logger instead of System.out
            System.out.println("Error creating table: " + e.getMessage());
        }
    }

    /**
     * Fetches all rooms from the database.
     * @return A list of all rooms.
     */
    public List<rooms> getAllRooms() {
        List<rooms> roomList = new ArrayList<>();
        String sql = "SELECT room_id, hostel_id, room_no, room_space FROM rooms";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                rooms room = new rooms(
                    rs.getString("room_id"),
                    rs.getString("hostel_id"),
                    rs.getInt("room_no"),
                    rs.getInt("room_space")
                );
                roomList.add(room);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching rooms: " + e.getMessage());
        }
        return roomList;
    }

    /**
     * Inserts a new room into the database.
     * @param room The room object to insert.
     * @throws SQLException if a database access error occurs.
     */
    public void insertRoom(rooms room) throws SQLException {
        String sql = "INSERT INTO rooms(room_id, hostel_id, room_no, room_space) VALUES(?, ?, ?, ?)";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, room.getRoomId());
            pstmt.setString(2, room.getHostelId());
            pstmt.setInt(3, room.getRoomNo());
            pstmt.setInt(4, room.getRoomSpace());
            pstmt.executeUpdate();
        }
        // The calling method (in AdminPanel) will handle the SQLException.
    }

    /**
     * Deletes a room from the database by its ID.
     * @param roomId The ID of the room to delete.
     * @throws SQLException if a database access error occurs.
     */
    public void deleteRoom(String roomId) throws SQLException {
        String sql = "DELETE FROM rooms WHERE room_id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, roomId);
            pstmt.executeUpdate();
        }
    }

    /**
     * Updates an existing room's details.
     * @param roomId The ID of the room to update.
     * @param newHostelId The new hostel ID.
     * @param newRoomNo The new room number.
     * @param newRoomSpace The new room space.
     * @throws SQLException if a database access error occurs.
     */
    public void updateRoom(String roomId, String newHostelId, int newRoomNo, int newRoomSpace) throws SQLException {
        String sql = "UPDATE rooms SET hostel_id = ?, room_no = ?, room_space = ? WHERE room_id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newHostelId);
            pstmt.setInt(2, newRoomNo);
            pstmt.setInt(3, newRoomSpace);
            pstmt.setString(4, roomId);
            pstmt.executeUpdate();
        }
    }

    public boolean decrementRoomSpace(String roomId) {
        String sql = "UPDATE rooms SET room_space = room_space - 1 WHERE room_id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, roomId);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0; // Returns true if one row was changed
        } catch (SQLException e) {
            System.err.println("Error decrementing room space: " + e.getMessage());
            return false;
        }
    }
}