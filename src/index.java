import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class index extends JFrame{
    public index(){
        setSize(600, 600);
        setVisible(true);
        setTitle("Hostel Allocation");
        setLayout(null);
        getContentPane().setBackground(new Color(30,30,30));
        setLocationRelativeTo(null);
        setResizable(false);

        JLabel label=new JLabel("WELCOME TO HOSTEL ALLOCATION SYSTEM");
        label.setBounds(70, 10, 460, 40);
        label.setFont(new Font("Arial",Font.BOLD,20));
        label.setForeground(new Color(250, 250, 240));
        add(label);

        JButton admin=new JButton("ADMIN PAGE");
        admin.setFont(new Font("Roboto", Font.BOLD, 14));
        admin.setSize(100,60);
        admin.setBounds(220, 200, 150, 40);
        admin.setBackground(new Color(0, 120, 215));
        admin.setForeground(new Color(255, 255, 255));
        admin.setBorderPainted(false);
        admin.setFocusPainted(false);
        admin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                    dispose();
                    new adminpage();
            }
        });

        JButton student=new JButton("STUDENT PAGE");
        student.setFont(new Font("Roboto", Font.BOLD, 14));
        student.setSize(100,60);
        student.setBounds(220, 280, 150, 40);
        student.setBackground(new Color(0, 120, 215));
        student.setForeground(new Color(255, 255, 255));
        student.setBorderPainted(false);
        student.setFocusPainted(false);
        student.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                new studentpage();
            }
        });
        
        add(admin);
        add(student);
    }
    public static void main(String[] args) {
        new index();
}
}