import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.StringTokenizer;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class studentlogin extends JFrame{

     private static final String DB_URL = "jdbc:sqlite:allocations.db";

     private String Studentname="";
     private String Roomid="";
     private String[] Hosteldetails=new String[3]; 
     private String detailsfield="";

     public studentlogin() {

    }

    public studentlogin(String studentid){
        setTitle("Hostel Allocation");
        setSize(600, 600);
        setVisible(true);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        getContentPane().setBackground(new Color(30,30,30));

        Studentname=getname(studentid);
        if(Studentname==null)
        Studentname="STUDENT";
        else
        Studentname=Studentname.toUpperCase();

        Roomid=getroomid(studentid);
        Hosteldetails=hosteldetails();
        if(Hosteldetails[0]==null)
        detailsfield="Sorry! You have not been allocated in any Room. Please Try Again later!! ";
        else
        detailsfield="Congratulations on getting room "+ Roomid +" in " + Hosteldetails[1]+" Block "+Hosteldetails[2]+"!!";
        
    


        JLabel label=new JLabel("WELCOME,"+Studentname);
        label.setBounds(170,10,300,40);
        label.setFont(new Font("Arial",Font.BOLD,20));
        label.setForeground(new Color(250,250,250));
        add(label);
         
        JLabel text=new JLabel(detailsfield);
        text.setBounds(20,100,500,40);
        text.setFont(new Font("Arial",Font.BOLD,16));
        text.setForeground(new Color(0,125,210));
        add(text);

        JButton logout=new JButton("LOGOUT");
        logout.setFont(new Font("Roboto", Font.BOLD, 14));
        logout.setSize(100,60);
        logout.setBounds(200, 250, 150, 40);
        logout.setBackground(new Color(255,0,0));
        logout.setBorderPainted(false);
        logout.setFocusPainted(false);
        add(logout);
        logout.addActionListener(new ActionListener(){
           @Override
           public void actionPerformed(ActionEvent ae ){
            dispose();
            new index();

           }
        });




    }

    public String getname(String studentId){

       String sql = "SELECT name FROM student_allocation WHERE studentid = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, studentId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getString("name");
            }
        } catch (SQLException e) {
            System.err.println("Error checking allocation status: " + e.getMessage());
        }
        return null;
    }

    public String getroomid(String studentId){
        String sql = "SELECT room_id FROM student_allocation WHERE studentid = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, studentId);
            ResultSet rs = pstmt.executeQuery();
             if (rs.next()) {
                return rs.getString("room_id");
            }
        } catch (SQLException e) {
            System.err.println("Error checking allocation status: " + e.getMessage());
        }
        return null;
    }
    public String[] hosteldetails(){

        String[] details=new String[3];
        StringTokenizer st=new StringTokenizer(Roomid,"-");
        int i=0;
        while(st.hasMoreTokens()){
            details[i++]=st.nextToken();
        }
        return details;
    }
}