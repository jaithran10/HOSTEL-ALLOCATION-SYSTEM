import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

public class studentregister extends JFrame {
    JTextArea namearea, idarea, passwordarea, DOBarea, usernamearea, rollnoarea, coursearea,
            yeararea, distancearea, percentilearea, phonenoarea, addressarea;
    JButton selectcourse, register;

    private StudentDatabase dbManager;

    public studentregister() {
        
        dbManager = new StudentDatabase();
        StudentDatabase.createNewDatabase();

        UIManager.put("OptionPane.background",new Color(30,30,30));
        UIManager.put("OptionPane.messageForeground",Color.WHITE);
        UIManager.put("Panel.background",new Color(30,30,30));
        UIManager.put("Button.background",new Color(0, 120, 215));
        UIManager.put("Button.foreground",Color.WHITE);
        UIManager.put("Button.focus",UIManager.get("Button.background"));
        UIManager.put("Button.showFocus",Boolean.FALSE);
        UIManager.put("Button.rolloverEnabled",Boolean.FALSE);

        setSize(700, 700);
        setTitle("Hostel Allocation");
        setLayout(null);
        getContentPane().setBackground(new Color(30,30,30));
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(30,30,30));
        panel.setPreferredSize(new Dimension(680, 1300));

        JScrollPane pane = new JScrollPane(panel);
        pane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        pane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        pane.setBounds(0, 0, 685, 660);

        JLabel label = new JLabel("STUDENT REGISTRATION FORM");
        label.setBounds(180, 10, 350, 40);
        label.setFont(new Font("Arial",Font.BOLD,20));
        label.setForeground(new Color(255, 253, 208));
        panel.add(label);

        JLabel name = new JLabel("NAME:");
        name.setBounds(100, 100, 200, 40);
        name.setFont(new Font("Arial",Font.BOLD,14));
        name.setForeground(new Color(0, 255, 255));
        panel.add(name);

        namearea = new JTextArea("NAME........");
        namearea.setBounds(200, 140, 200, 40);
        namearea.setBorder(new EmptyBorder(15,10,15,10));
        namearea.setFont(new Font("Arial",Font.BOLD,13));
        panel.add(namearea);

        JLabel studentid = new JLabel("STUDENT ID:");
        studentid.setBounds(100, 180, 200, 40);
        studentid.setFont(new Font("Arial",Font.BOLD,14));
        studentid.setForeground(new Color(0, 255, 255));
        panel.add(studentid);

        idarea = new JTextArea("STUDENT ID........");
        idarea.setBounds(200, 220, 200, 40);
        idarea.setBorder(new EmptyBorder(15,10,15,10));
        idarea.setFont(new Font("Arial",Font.BOLD,13));
        panel.add(idarea);

        JLabel password = new JLabel("PASSWORD:");
        password.setBounds(100, 260, 200, 40);
        password.setFont(new Font("Arial",Font.BOLD,14));
        password.setForeground(new Color(0, 255, 255));
        panel.add(password);

        passwordarea = new JTextArea("PASSWORD........");
        passwordarea.setBounds(200, 300, 200, 40);
        passwordarea.setBorder(new EmptyBorder(15,10,15,10));
        passwordarea.setFont(new Font("Arial",Font.BOLD,13));
        panel.add(passwordarea);

        JLabel DOB = new JLabel("DATE OF BIRTH:");
        DOB.setBounds(100, 340, 200, 40);
        DOB.setFont(new Font("Arial",Font.BOLD,14));
        DOB.setForeground(new Color(0, 255, 255));
        panel.add(DOB);

        DOBarea = new JTextArea("DD|MM|YYYY........");
        DOBarea.setBounds(200, 380, 200, 40);
        DOBarea.setBorder(new EmptyBorder(15,10,15,10));
        DOBarea.setFont(new Font("Arial",Font.BOLD,13));
        panel.add(DOBarea);

        JLabel studentusername = new JLabel("USERNAME:");
        studentusername.setBounds(100, 420, 200, 40);
        studentusername.setFont(new Font("Arial",Font.BOLD,14));
        studentusername.setForeground(new Color(0, 255, 255));
        panel.add(studentusername);

        usernamearea = new JTextArea("USERNAME........");
        usernamearea.setBounds(200, 460, 200, 40);
        usernamearea.setBorder(new EmptyBorder(15,10,15,10));
        usernamearea.setFont(new Font("Arial",Font.BOLD,13));
        panel.add(usernamearea);

        JLabel rollno = new JLabel("ROLL NO:");
        rollno.setBounds(100, 500, 200, 40);
        rollno.setFont(new Font("Arial",Font.BOLD,14));
        rollno.setForeground(new Color(0, 255, 255));
        panel.add(rollno);

        rollnoarea = new JTextArea("ROLL NO........");
        rollnoarea.setBounds(200, 540, 200, 40);
        rollnoarea.setBorder(new EmptyBorder(15,10,15,10));
        rollnoarea.setFont(new Font("Arial",Font.BOLD,13));
        panel.add(rollnoarea);

        JLabel course = new JLabel("COURSE:");
        course.setBounds(100, 580, 200, 40);
        course.setFont(new Font("Arial",Font.BOLD,14));
        course.setForeground(new Color(0, 255, 255));
        panel.add(course);

        coursearea = new JTextArea("COURSE........");
        coursearea.setBounds(200, 620, 200, 40);
        coursearea.setBorder(new EmptyBorder(15,10,15,10));
        coursearea.setFont(new Font("Arial",Font.BOLD,13));
        panel.add(coursearea);

        selectcourse = new JButton("SELECT");
        selectcourse.setBounds(420, 630, 100, 20);
        selectcourse.setBackground(new Color(0, 120, 215));
        selectcourse.setForeground(new Color(255, 255, 255));
        selectcourse.setBorderPainted(false);
        selectcourse.setFocusPainted(false);
        selectcourse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                CourseSelectionVertical selection = new CourseSelectionVertical();
                coursearea.setText(selection.getSelectedCourse());
            }
        });
        panel.add(selectcourse);

        JLabel year = new JLabel("YEAR:");
        year.setBounds(100, 660, 200, 40);
        year.setFont(new Font("Arial",Font.BOLD,14));
        year.setForeground(new Color(0, 255, 255));
        panel.add(year);

        yeararea = new JTextArea("ENTER 1,2,3 or 4........");
        yeararea.setBounds(200, 700, 200, 40);
        yeararea.setBorder(new EmptyBorder(15,10,15,10));
        yeararea.setFont(new Font("Arial",Font.BOLD,13));
        panel.add(yeararea);

        JLabel distance = new JLabel("DISTANCE:");
        distance.setBounds(100, 740, 200, 40);
        distance.setFont(new Font("Arial",Font.BOLD,14));
        distance.setForeground(new Color(0, 255, 255));
        panel.add(distance);

        distancearea = new JTextArea("DISTANCE IN KM EG: 12KM...");
        distancearea.setBounds(200, 780, 200, 40);
        distancearea.setBorder(new EmptyBorder(15,10,15,10));
        distancearea.setFont(new Font("Arial",Font.BOLD,13));
        panel.add(distancearea);

        JLabel percentile = new JLabel("PERCENTILE:");
        percentile.setBounds(100, 820, 200, 40);
        percentile.setFont(new Font("Arial",Font.BOLD,14));
        percentile.setForeground(new Color(0, 255, 255));
        panel.add(percentile);

        percentilearea = new JTextArea("PERCENTILE...");
        percentilearea.setBounds(200, 860, 200, 40);
        percentilearea.setBorder(new EmptyBorder(15,10,15,10));
        percentilearea.setFont(new Font("Arial",Font.BOLD,13));
        panel.add(percentilearea);

        JLabel phoneno = new JLabel("PHONE NUMBER:");
        phoneno.setBounds(100, 900, 200, 40);
        phoneno.setFont(new Font("Arial",Font.BOLD,14));
        phoneno.setForeground(new Color(0, 255, 255));
        panel.add(phoneno);

        phonenoarea = new JTextArea("PHONE NUMBER...");
        phonenoarea.setBounds(200, 940, 200, 40);
        phonenoarea.setBorder(new EmptyBorder(15,10,15,10));
        phonenoarea.setFont(new Font("Arial",Font.BOLD,13));
        panel.add(phonenoarea);

        JLabel address = new JLabel("ADDRESS:");
        address.setBounds(100, 980, 200, 40);
        address.setFont(new Font("Arial",Font.BOLD,14));
        address.setForeground(new Color(0, 255, 255));
        panel.add(address);

        addressarea = new JTextArea("ADDRESS...");
        addressarea.setBounds(200, 1020, 200, 80);
        addressarea.setBorder(new EmptyBorder(15,10,15,10));
        addressarea.setFont(new Font("Arial",Font.BOLD,13));
        panel.add(addressarea);

        register = new JButton("REGISTER");
        register.setFont(new Font("Roboto", Font.BOLD, 14));
        register.setBounds(200, 1160, 200, 40);
        register.setBackground(new Color(0, 120, 215));
        register.setForeground(new Color(255, 255, 255));
        register.setBorderPainted(false);
        register.setFocusPainted(false);
        register.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent e) {
                if (validateInputs()) {
                    try {
                        String name = namearea.getText().trim();
                        String studentId = idarea.getText().trim();
                        String password = passwordarea.getText().trim();
                        String dob = DOBarea.getText().trim();
                        String username = usernamearea.getText().trim();
                        String course = coursearea.getText().trim();
                        String phone = phonenoarea.getText().trim();
                        String address = addressarea.getText().trim();
                        
                        int rollNo = Integer.parseInt(rollnoarea.getText().trim());
                        int year = Integer.parseInt(yeararea.getText().trim());
                        String distanceStr = distancearea.getText().toUpperCase().replace("KM", "").trim();
                        double distance = Double.parseDouble(distanceStr);
                        double percentile = Double.parseDouble(percentilearea.getText().trim());

                        // Create the student object
                        student newStudent = new student(name, studentId, rollNo, phone, distance, percentile, course, year, username, password, dob, address);
                        
                        // Pass the object to the database manager
                        boolean success = dbManager.registerStudent(newStudent);

                        if (success) {
                            JOptionPane.showMessageDialog(studentregister.this, "Successful Registration");
                            dispose();
                        } else {
                            JOptionPane.showMessageDialog(studentregister.this, "Registration Failed. Username or Student ID may already exist.", "Database Error", JOptionPane.ERROR_MESSAGE);
                        }

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(studentregister.this, "Please enter valid numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(studentregister.this, "Please check your inputs.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        panel.add(register);

        add(pane);
        SwingUtilities.invokeLater(() -> pane.getViewport().setViewPosition(new java.awt.Point(0, 0)));
        setVisible(true);
    }

    private boolean validateInputs() {
        if (namearea.getText().trim().isEmpty() || namearea.getText().contains("NAME")) return false;
        if (idarea.getText().trim().isEmpty() || idarea.getText().contains("STUDENT ID")) return false;
        if (passwordarea.getText().trim().length() < 6) return false;
        if (!DOBarea.getText().matches("\\d{2}\\|\\d{2}\\|\\d{4}")) return false;
        if (usernamearea.getText().trim().isEmpty() || usernamearea.getText().contains("USERNAME")) return false;
        if (rollnoarea.getText().trim().isEmpty() || rollnoarea.getText().contains("ROLL")) return false;
        if (coursearea.getText().trim().isEmpty() || coursearea.getText().contains("COURSE")) return false;
        try {
            int yearVal = Integer.parseInt(yeararea.getText().trim());
            if (yearVal < 1 || yearVal > 4) return false;
        } catch (NumberFormatException ex) { return false; }
        if (!distancearea.getText().toUpperCase().matches("\\d+KM")) return false;
        try {
            double p = Double.parseDouble(percentilearea.getText().trim());
            if (p < 0 || p > 100) return false;
        } catch (NumberFormatException ex) { return false; }
        if (!phonenoarea.getText().matches("\\d{10}")) return false;
        if (addressarea.getText().trim().isEmpty() || addressarea.getText().contains("ADDRESS")) return false;
        return true;
    }

}
