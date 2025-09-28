import java.awt.Color;
import javax.swing.*;

public class CourseSelectionVertical{
   
    String selectedCourse ;

    public CourseSelectionVertical(){

        UIManager.put("OptionPane.background",new Color(30,30,30));
        UIManager.put("OptionPane.messageForeground",Color.WHITE);
        UIManager.put("Panel.background",new Color(30,30,30));
        UIManager.put("Label.foreground",new Color (0, 255, 255));
        UIManager.put("RadioButton.background",new Color(30,30,30));
        UIManager.put("RadioButton.foreground",Color.WHITE);
        UIManager.put("Panel.background",new Color(30,30,30));
        UIManager.put("RadioButton.opaque", false);

        // Create radio buttons (hard-coded)
        JRadioButton cseBtn   = new JRadioButton("BTech.CSE");

        JRadioButton eceBtn   = new JRadioButton("BTech.ECE");
        JRadioButton eeeBtn   = new JRadioButton("BTech.EEE");
        JRadioButton mechBtn  = new JRadioButton("BTech.MECH");
        JRadioButton civilBtn = new JRadioButton("BTech.CIVIL");
        JRadioButton otherBtn = new JRadioButton("BTech.Other");


        // Group buttons (only one can be selected at a time)
        ButtonGroup group = new ButtonGroup();
        group.add(cseBtn);
        group.add(eceBtn);
        group.add(eeeBtn);
        group.add(mechBtn);
        group.add(civilBtn);
        group.add(otherBtn);

        // Add to panel with vertical layout
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); // vertical alignment
        panel.add(cseBtn);
        panel.add(eceBtn);
        panel.add(eeeBtn);
        panel.add(mechBtn);
        panel.add(civilBtn);
        panel.add(otherBtn);

        // Show dialog
        int result = JOptionPane.showConfirmDialog(
                null, panel, "Select Course", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            selectedCourse = null;
            if (cseBtn.isSelected())   selectedCourse = "BTech.CSE";
            if (eceBtn.isSelected())   selectedCourse = "BTech.ECE";
            if (eeeBtn.isSelected())   selectedCourse = "BTech.EEE";
            if (mechBtn.isSelected())  selectedCourse = "BTech.MECH";
            if (civilBtn.isSelected()) selectedCourse = "BTech.CIVIL";
            if (otherBtn.isSelected()) selectedCourse = "BTech.Other";

            if (selectedCourse != null) {
                JOptionPane.showMessageDialog(null, "You selected: " + selectedCourse);
            } else {
                JOptionPane.showMessageDialog(null, "No course selected!");
            }
        }
    }
       public String getSelectedCourse() {
        return selectedCourse;
         }
}