/**
 * Data model representing a single student.
 * This class now includes fields to track hostel allocation status.
 */
public class student {

    private String Student_name;
    private String Student_id;
    private int Roll_no;
    private String phone_no;
    private double distance;
    private double percentile;
    private String Course;
    private int year;
    private String username;
    private String password;
    private String DOB;
    private String address;

    // --- NEW FIELDS TO TRACK ALLOCATION ---
    private boolean isAllocated;
    private String allocated_room_id;
    private String allocated_hostel_id;
    private int allocated_room_no;

    public student(String Student_name, String Student_id, int Roll_no, String phone_no, double distance, double percentile, String Course, int year, String username, String password, String DOB, String address) {
        this.Student_name = Student_name;
        this.Student_id = Student_id;
        this.Roll_no = Roll_no;
        this.phone_no = phone_no;
        this.distance = distance;
        this.percentile = percentile;
        this.Course = Course;
        this.year = year;
        this.username = username;
        this.password = password;
        this.DOB = DOB;
        this.address = address;
        this.isAllocated = false; // Defaults to not allocated
    }

    // --- GETTERS for all fields ---
    public String getStudent_name() { return Student_name; }
    public String getStudent_id() { return Student_id; }
    public int getRoll_no() { return Roll_no; }
    public String getPhone_no() { return phone_no; }
    public double getDistance() { return distance; }
    public double getPercentile() { return percentile; }
    public String getCourse() { return Course; }
    public int getYear() { return year; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getDOB() { return DOB; }
    public String getAddress() { return address; }
    public boolean isAllocated() { return isAllocated; }
    public String getAllocated_room_id() { return allocated_room_id; }
    public String getAllocated_hostel_id() { return allocated_hostel_id; }
    public int getAllocated_room_no() { return allocated_room_no; }

    // --- SETTERS for allocation details ---
    public void setAllocated(boolean allocated) { isAllocated = allocated; }
    public void setAllocated_room_id(String allocated_room_id) { this.allocated_room_id = allocated_room_id; }
    public void setAllocated_hostel_id(String allocated_hostel_id) { this.allocated_hostel_id = allocated_hostel_id; }
    public void setAllocated_room_no(int allocated_room_no) { this.allocated_room_no = allocated_room_no; }


    // --- Business Logic (Unchanged) ---
    public double distance_marks() {
        if (distance <= 30.0) return 5.0;
        else if (distance > 30.0 && distance <= 50.0) return 10.0;
        else if (distance > 50.0 && distance <= 100.0) return 15.0;
        else if (distance > 100.0 && distance <= 200.0) return 25.0;
        else if (distance > 200.0 && distance <= 400.0) return 35.0;
        else if (distance > 400.0 && distance <= 800.0) return 45.0;
        else return 50.0;
    }

    public double markson100() {
        double marks_distance = distance_marks();
        double marks_percentile = percentile / 2;
        return marks_distance + marks_percentile;
    }
}