import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AdminPanel extends JFrame {

    private final JTable table;
    private final DefaultTableModel model;
    private final Database db;
     private final AllocationDatabase allocDb;

    public AdminPanel() {
        db = new Database();
        allocDb=new  AllocationDatabase();

        // --- UI Styling Variables ---
        Color darkBg = new Color(30, 30, 30);
        Color textColor = new Color(220, 220, 220);
        Color panelBg = new Color(50, 50, 50);
        Color buttonBg = new Color(0, 120, 215);
        Font generalFont = new Font("ARIAL", Font.PLAIN, 14);

        UIManager.put("Button.background",buttonBg);
        UIManager.put("Button.foreground",Color.WHITE);
        UIManager.put("Button.focus",UIManager.get("Button.background"));
        UIManager.put("Button.showFocus",Boolean.FALSE);
        UIManager.put("Button.rolloverEnabled",Boolean.FALSE);
        UIManager.put("Button.select",UIManager.get("Button.background"));

        UIManager.put("OptionPane.background",darkBg);
        UIManager.put("OptionPane.messageForeground",Color.WHITE);
        UIManager.put("Panel.background",darkBg);
        UIManager.put("Label.foreground",new Color (0, 255, 255));

        // --- Frame Setup ---
        setTitle("Hostel Admin - Room Management");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        getContentPane().setBackground(darkBg);
        setLocationRelativeTo(null);

        // --- Table Model ---
        model = new DefaultTableModel(new String[]{"Room ID", "Hostel ID", "Room No", "Room Space"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(model);
        refreshTable();

        // --- Table Styling ---
        table.setBackground(panelBg);
        table.setForeground(textColor);
        table.setFont(generalFont);
        table.setFillsViewportHeight(true); // Ensures table background fills the scroll pane
        table.getTableHeader().setBackground(darkBg);
        table.getTableHeader().setForeground(textColor);
        table.getTableHeader().setFont(generalFont.deriveFont(Font.BOLD,15f));
        table.setRowHeight(25); // Add some padding to rows

        // --- Scroll Pane Styling ---
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(panelBg);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Add padding around table
        add(scrollPane, BorderLayout.CENTER);

        // --- Button Panel and Button Styling ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10)); // Better layout
        buttonPanel.setBackground(darkBg);

        JButton addBtn = new JButton("Add Room");
        JButton delBtn = new JButton("Delete Room");
        JButton editBtn = new JButton("Edit Room");
        JButton morebtn = new JButton("More Options"); 

        // Apply style to all buttons using a loop
        for (JButton btn : new JButton[]{addBtn, delBtn, editBtn,morebtn}) {
            btn.setBackground(buttonBg);
            btn.setForeground(textColor);
            btn.setFont(generalFont);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(90, 90, 90)),
                BorderFactory.createEmptyBorder(5, 15, 5, 15) // Top, Left, Bottom, Right padding
            ));
        }

        addBtn.addActionListener(e -> addRoomDialog());
        delBtn.addActionListener(e -> deleteRoom());
        editBtn.addActionListener(e -> editRoomDialog());
        morebtn.addActionListener(e-> MoreOPtions());

        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(delBtn);
        buttonPanel.add(morebtn);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        model.setRowCount(0); // Clear table
        List<rooms> roomList = db.getAllRooms();
        for (rooms r : roomList) {
            model.addRow(new Object[]{r.getRoomId(), r.getHostelId(), r.getRoomNo(), r.getRoomSpace()});
        }
    }

    private void addRoomDialog() {
        JTextField roomIdField = new JTextField();
        JTextField hostelIdField = new JTextField();
        JTextField roomNoField = new JTextField();
        JTextField roomSpaceField = new JTextField();

        // Use a JPanel with GridLayout for a cleaner dialog layout
        JPanel dialogPanel = new JPanel(new GridLayout(0, 2, 10, 10)); // rows, cols, hgap, vgap
        dialogPanel.add(new JLabel("Room ID:"));
        dialogPanel.add(roomIdField);
        dialogPanel.add(new JLabel("Hostel ID:"));
        dialogPanel.add(hostelIdField);
        dialogPanel.add(new JLabel("Room No:"));
        dialogPanel.add(roomNoField);
        dialogPanel.add(new JLabel("Room Space:"));
        dialogPanel.add(roomSpaceField);

        int option = JOptionPane.showConfirmDialog(this, dialogPanel, "Add New Room", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (option != JOptionPane.OK_OPTION) return;

        String roomId = roomIdField.getText().trim();
        String hostelId = hostelIdField.getText().trim();
        if (roomId.isEmpty() || hostelId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Room ID and Hostel ID cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int roomNo = Integer.parseInt(roomNoField.getText().trim());
            int roomSpace = Integer.parseInt(roomSpaceField.getText().trim());

            rooms newRoom = new rooms(roomId, hostelId, roomNo, roomSpace);
            db.insertRoom(newRoom);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Room added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Room No and Room Space must be valid numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteRoom() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a room to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String roomId = (String) model.getValueAt(selectedRow, 0);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete Room ID: " + roomId + "?\nThis will also remove any student allocation for this room.",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                // --- FIXED LOGIC ---
                // 1. First, delete the allocation record associated with the room.
                allocDb.deleteAllocationByRoomId(roomId);

                // 2. Then, delete the room itself.
                db.deleteRoom(roomId);
                
                // 3. Refresh the table to show the change.
                refreshTable();
                
                JOptionPane.showMessageDialog(this, "Room and any associated allocations deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editRoomDialog() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a room to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String roomId = (String) model.getValueAt(selectedRow, 0);
        String hostelId = (String) model.getValueAt(selectedRow, 1);
        int roomNo = (int) model.getValueAt(selectedRow, 2);
        int roomSpace = (int) model.getValueAt(selectedRow, 3);

        JTextField hostelIdField = new JTextField(hostelId);
        JTextField roomNoField = new JTextField(String.valueOf(roomNo));
        JTextField roomSpaceField = new JTextField(String.valueOf(roomSpace));

        JPanel dialogPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        dialogPanel.add(new JLabel("Room ID:"));
        dialogPanel.add(new JLabel(roomId)); // Display Room ID as non-editable text
        dialogPanel.add(new JLabel("Hostel ID:"));
        dialogPanel.add(hostelIdField);
        dialogPanel.add(new JLabel("Room No:"));
        dialogPanel.add(roomNoField);
        dialogPanel.add(new JLabel("Room Space:"));
        dialogPanel.add(roomSpaceField);

        int option = JOptionPane.showConfirmDialog(this, dialogPanel, "Edit Room", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (option != JOptionPane.OK_OPTION) return;

        try {
            String newHostelId = hostelIdField.getText().trim();
            int newRoomNo = Integer.parseInt(roomNoField.getText().trim());
            int newRoomSpace = Integer.parseInt(roomSpaceField.getText().trim());

            db.updateRoom(roomId, newHostelId, newRoomNo, newRoomSpace);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Room updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Room No and Room Space must be valid numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void MoreOPtions(){
        Point location=getLocation();
        int width=getWidth();
        
        int xAbscissa=location.x+width+10;
        int yOrdinate=location.y;
        new moreoptions(this,xAbscissa, yOrdinate);

    }
}