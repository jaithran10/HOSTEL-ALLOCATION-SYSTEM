/**
 * Data model representing a single room from the hostel database.
 * This replaces the old 'rooms.java' UI class to prevent conflicts.
 */
public class rooms {
    private String roomId;
    private String hostelId;
    private int roomNo;
    private int roomSpace;

    public rooms(String roomId, String hostelId, int roomNo, int roomSpace) {
        this.roomId = roomId;
        this.hostelId = hostelId;
        this.roomNo = roomNo;
        this.roomSpace = roomSpace;
    }

    // --- GETTERS ---
    public String getRoomId() { return roomId; }
    public String getHostelId() { return hostelId; }
    public int getRoomNo() { return roomNo; }
    public int getRoomSpace() { return roomSpace; }
}