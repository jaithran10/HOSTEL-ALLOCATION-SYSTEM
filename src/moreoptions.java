import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class moreoptions extends JFrame {

    private final StudentDatabase studentDbManager;
    private final Database roomDbManager;
    private final AllocationDatabase allocDbManager;
    private final DefaultTableModel studentTableModel;
    private AdminPanel parent;

    public moreoptions(AdminPanel parent,int x, int y) {
        // Initialize all necessary database managers
        studentDbManager = new StudentDatabase();
        roomDbManager = new Database();
        allocDbManager = new AllocationDatabase();
        this.parent=parent;

        // --- UI Setup (UNCHANGED) ---
        setTitle("Admin - More Options");
        setSize(700, 500);
        setLocation(x, y);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(30, 30, 30));
        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(50, 50, 50));
        buttonPanel.setLayout(new FlowLayout());

        JButton importBtn = new JButton("Import Student List");
        JButton allocateBtn = new JButton("Allocate Students");
        JButton viewAllocBtn = new JButton("View Allocations");
        JButton clearAllocBtn = new JButton("Clear Allocations");
        JButton clearStudentsBtn = new JButton("Clear Students DB");
        JButton logoutBtn = new JButton("Logout");

        for (JButton btn : new JButton[]{importBtn, allocateBtn, viewAllocBtn, clearAllocBtn, clearStudentsBtn,  logoutBtn}) {
            btn.setBackground(new Color(0, 120, 215));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            buttonPanel.add(btn);
        }

        String[] columnNames = {"Student ID", "Name", "Roll No", "Course", "Year", "Marks"};
        studentTableModel = new DefaultTableModel(columnNames, 0);
        JTable studentTable = new JTable(studentTableModel);
        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setPreferredSize(new Dimension(680, 350));

        add(buttonPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // --- Button Actions (FIXED) ---
        importBtn.addActionListener(e -> importStudents());
        allocateBtn.addActionListener(e -> allocateStudents());
        viewAllocBtn.addActionListener(e -> viewAllocations());
        logoutBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                dispose();
                parent.dispose();
                new index().setVisible(true);
            }
        });
        clearAllocBtn.addActionListener(e -> {
            // 1. Show a confirmation dialog to the user
            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete ALL allocation records?\nThis action cannot be undone.",
                "Confirm Clear",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

            // 2. Only proceed if the user clicks "Yes"
            if (choice == JOptionPane.YES_OPTION) {
                boolean success = allocDbManager.clearAllAllocations();
                if (success) {
                    JOptionPane.showMessageDialog(this, "All allocation records have been successfully deleted.", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "An error occurred while clearing the allocations.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        clearStudentsBtn.addActionListener(e -> {
            // 1. Show a confirmation dialog
            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete ALL student records?\nThis action cannot be undone.",
                "Confirm Clear Students",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

            // 2. Only proceed if the user clicks "Yes"
            if (choice == JOptionPane.YES_OPTION) {
                boolean success = studentDbManager.clearAllStudents();
                if (success) {
                    JOptionPane.showMessageDialog(this, "All student records have been successfully deleted.", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "An error occurred while clearing the student records.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        setVisible(true);
    }

    private void importStudents() {
        studentTableModel.setRowCount(0); // Clear old data
        List<student> studentList = studentDbManager.getAllStudents();

        for (student s : studentList) {
            studentTableModel.addRow(new Object[]{
                    s.getStudent_id(),
                    s.getStudent_name(),
                    s.getRoll_no(),
                    s.getCourse(),
                    s.getYear(),
                    s.markson100()
            });
        }
    }

    private void allocateStudents() {
        // Get all unallocated students, sorted by marks
        List<student> unallocatedStudents = studentDbManager.getAllStudents();
        // Get all rooms with space
        List<rooms> availableRooms = roomDbManager.getAllRooms();

        int successCount = 0;
        int failCount = 0;

        for (student student : unallocatedStudents) {
            // Check if student is already in the allocation table
            if (allocDbManager.isStudentAllocated(student.getStudent_id())) {
                continue; // Skip if already allocated
            }

            // Find the first room with space > 0
            rooms roomToAllocate = null;
            for (rooms room : availableRooms) {
                if (room.getRoomSpace() > 0) {
                    roomToAllocate = room;
                    break;
                }
            }

            if (roomToAllocate != null) {
                // Perform allocation
                boolean allocSuccess = allocDbManager.createAllocation(
                        student.getStudent_id(),
                        student.getStudent_name(),
                        roomToAllocate.getRoomId(),
                        String.valueOf(roomToAllocate.getRoomNo())
                );

                if (allocSuccess) {
                    // Decrement room space in the database
                    roomDbManager.decrementRoomSpace(roomToAllocate.getRoomId());
                    successCount++;
                    // "Use up" this room for this run by setting its space to 0 in our list
                    // This is a temporary fix for the demo; a more robust solution would re-fetch the list
                    availableRooms.remove(roomToAllocate);
                } else {
                    failCount++;
                }
            } else {
                // No more rooms with space
                failCount++;
            }
        }
        JOptionPane.showMessageDialog(this,
                "Allocation Complete.\n\nSuccessful: " + successCount + "\nFailed or Skipped: " + failCount,
                "Allocation Result", JOptionPane.INFORMATION_MESSAGE);
    }

    private void viewAllocations() {
        JFrame allocFrame = new JFrame("Student Allocations");
        allocFrame.setSize(700, 400);
        allocFrame.setLocationRelativeTo(this);

        String[] colNames = {"Student ID", "Name", "Room ID", "Room No"};
        DefaultTableModel allocModel = new DefaultTableModel(colNames, 0);
        JTable allocTable = new JTable(allocModel);
        JScrollPane scroll = new JScrollPane(allocTable);
        allocFrame.add(scroll);

        List<String[]> allocations = allocDbManager.getAllAllocations();
        for(String[] row : allocations){
            allocModel.addRow(row);
        }

        allocFrame.setVisible(true);
    }

}