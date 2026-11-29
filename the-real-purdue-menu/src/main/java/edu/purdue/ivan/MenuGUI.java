package edu.purdue.ivan;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.JCheckBox;
import javax.swing.JButton;
j

public class MenuGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {


            MenuFrame menuFrame = new MenuFrame();
            menuFrame.setVisible(true);
        });
        
    }
    
}
