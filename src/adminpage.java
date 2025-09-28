import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

public class adminpage extends JFrame {

    private final  JTextArea usernamearea;
    private final  JTextArea passwordarea;

    public adminpage()
    {
      setSize(600, 600);
        setVisible(true);
        setTitle("Hostel Allocation");
        setLayout(null);
        getContentPane().setBackground(new Color(30,30,30));
        setLocationRelativeTo(null);
        setResizable(false);

        JLabel label=new JLabel("WELCOME,ADMIN");
        label.setBounds(200, 10, 200, 40);
        label.setFont(new Font("Arial",Font.BOLD,20));
        label.setForeground(new Color(255, 253, 208));
        add(label);

        JLabel username=new JLabel("USERNAME:");
        username.setBounds(100, 100, 200, 40);
        username.setFont(new Font("Arial",Font.BOLD,14));
        username.setForeground(new Color(0, 255, 255));
        add(username);
 
        usernamearea=new JTextArea("USERNAME........");
        usernamearea.setBounds(200, 140, 200, 40);
        usernamearea.setBorder(new EmptyBorder(15,10,15,10));
        usernamearea.setFont(new Font("Arial",Font.BOLD,13));
        add(usernamearea);

        JLabel password=new JLabel("PASSWORD:");
        password.setBounds(100, 180, 200, 40);
        password.setFont(new Font("Arial",Font.BOLD,14));
        password.setForeground(new Color(0, 255, 255));
        add(password);
 
        passwordarea=new JTextArea("PASSWORD........");
        passwordarea.setBounds(200, 220, 200, 40);
        passwordarea.setBorder(new EmptyBorder(15,10,15,10));
        passwordarea.setFont(new Font("Arial",Font.BOLD,13));
        add(passwordarea);

        JButton login=new JButton("LOGIN");
        login.setFont(new Font("Roboto", Font.BOLD, 14));
        login.setSize(100,60);
        login.setBounds(220, 300, 150, 40);
        login.setBackground(new Color(0, 120, 215));
        login.setForeground(new Color(255, 255, 255));
        login.setBorderPainted(false);
        login.setFocusPainted(false);
        add(login);
        login.addActionListener(
          new ActionListener(){
          
            @Override
            public void actionPerformed(ActionEvent e){
                String getusername=usernamearea.getText();
                String getpassword=passwordarea.getText();

                adminaccess access=new adminaccess(getusername, getpassword);
                if(!access.iscredentials())
                {
                  new WrongWindow(adminpage.this);
                }
                else
                {
                  dispose();
                  new AdminPanel().setVisible(true);
                }
            }

          }
        );
    }

    public String getusername(){
          return usernamearea.getText();
    }

    public String getpassword(){
        return passwordarea.getText();
    }
}
