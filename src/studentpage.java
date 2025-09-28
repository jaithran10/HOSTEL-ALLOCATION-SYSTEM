import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;


public class studentpage extends JFrame {
    public studentpage()
    {
      setSize(600, 600);
        setVisible(true);
        setTitle("Hostel Allocation");
        setLayout(null);
        getContentPane().setBackground(new Color(30,30,30));
        setLocationRelativeTo(null);
        setResizable(false);

        UIManager.put("OptionPane.background",new Color(30,30,30));
        UIManager.put("OptionPane.messageForeground",Color.WHITE);
        UIManager.put("Panel.background",new Color(30,30,30));
        UIManager.put("Button.background",new Color(0, 120, 215));
        UIManager.put("Button.foreground",Color.WHITE);
        UIManager.put("Button.focus",UIManager.get("Button.background"));
        UIManager.put("Button.showFocus",Boolean.FALSE);
        UIManager.put("Button.rolloverEnabled",Boolean.FALSE);

        JLabel label=new JLabel("WELCOME,STUDENT");
        label.setBounds(200, 10, 220, 40);
        label.setFont(new Font("Arial",Font.BOLD,20));
        label.setForeground(new Color(255, 253, 208));
        add(label);

        JLabel username=new JLabel("USERNAME:");
        username.setBounds(100, 100, 200, 40);
        username.setFont(new Font("Arial",Font.BOLD,14));
        username.setForeground(new Color(0, 255, 255));
        add(username);
 
        JTextArea usernamearea=new JTextArea("USERNAME........");
        usernamearea.setBounds(200, 140, 200, 40);
        usernamearea.setBorder(new EmptyBorder(15,10,15,10));
        usernamearea.setFont(new Font("Arial",Font.BOLD,13));
        add(usernamearea);

        JLabel password=new JLabel("PASSWORD:");
        password.setBounds(100, 180, 200, 40);
        password.setFont(new Font("Arial",Font.BOLD,14));
        password.setForeground(new Color(0, 255, 255));
        add(password);
 
        JTextArea passwordarea=new JTextArea("PASSWORD........");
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
        login.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e){
            studentaccess access=new studentaccess();
            boolean accesschecker=access.validate(usernamearea.getText().trim(),passwordarea.getText().trim());
            boolean passworderror=access.errorchecker;
            if(!accesschecker && passworderror){
                JOptionPane.showMessageDialog(studentpage.this,"PASSWORD ERROR","VALIDATION ERROR",JOptionPane.ERROR_MESSAGE);
            }
            else if(!accesschecker && !passworderror) {
                 JOptionPane.showMessageDialog(studentpage.this,"USERNAME ERROR","VALIDATION ERROR",JOptionPane.ERROR_MESSAGE);
            }
            else{
                JOptionPane.showMessageDialog(studentpage.this,"SUCCESSFUL VALIDATION","VALIDATION SUCCESSFULL",JOptionPane.INFORMATION_MESSAGE);
                //new allocationstatus(usernamearea.getText().trim())
                new studentlogin(access.studentid);
            }

            
           }
        });
        add(login);

        JButton register=new JButton("HAVEN'T REGISTERED");
        register.setFont(new Font("Roboto", Font.BOLD, 14));
        register.setSize(140,60);
        register.setBounds(200, 360, 200, 40);
        register.setBackground(new Color(0, 120, 215));
        register.setForeground(new Color(255, 255, 255));
        register.setBorderPainted(false);
        register.setFocusPainted(false);
        register.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                dispose();
                new studentregister();
            }
        });
        add(register);
    }
    
}
