import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class WrongWindow extends JDialog {

    public WrongWindow(JFrame parentFrame) {
        super(parentFrame, "Hostel Allocation", true); // true = modal

        setSize(350, 180);
        setLocationRelativeTo(parentFrame); // Center 
        setResizable(false);
        getContentPane().setBackground(new Color(30, 30, 30));
        setLayout(null); 

        JLabel messageLabel = new JLabel("INVALID CREDENTIALS");
        messageLabel.setBounds(70, 30, 250, 30);
        messageLabel.setForeground(Color.RED);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(messageLabel);

        JButton okButton = new JButton("OK");
        okButton.setBounds(120, 80, 100, 35);
        okButton.setFont(new Font("Roboto", Font.BOLD, 14));
        okButton.setBorderPainted(false);
        okButton.setFocusPainted(false);
        okButton.setBackground(new Color(0, 120, 215));
        okButton.setForeground(Color.WHITE);
        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        add(okButton);

        setVisible(true); 
    }
}
