package edu.purdue.ivan;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import java.util.ArrayList;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.awt.GridLayout;
import java.awt.BorderLayout;

public class MenuGUI {
    private ArrayList<FoodItem> foodItems;

    public MenuGUI(ArrayList<FoodItem> foodItems) {
        this.foodItems = foodItems;

        SwingUtilities.invokeLater(() -> {
            ArrayList<String> selectedTags = new ArrayList<>();
            JLabel label = new JLabel("Dietary Preferences");

            String[] availableTags = {
                "Vegetarian",
                "Vegan",
                "Coconut",
                "Eggs",
                "Fish",
                "Gluten",
                "Milk",
                "Peanuts",
                "Sesame",
                "Shellfish",
                "Soy",
                "Tree Nuts",
                "Wheat"
            };

            ArrayList<JCheckBox> checkBoxes = new ArrayList<>();

            JTextArea textArea = new JTextArea(10, 40);
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);

            JButton applyButton = new JButton("Apply Filters");
            applyButton.addActionListener(e -> {
                selectedTags.clear();
                for (JCheckBox checkBox : checkBoxes) {
                    if (checkBox.isSelected()) {
                        selectedTags.add(checkBox.getText());
                    }
                }

                System.out.println("Selected Tags: " + selectedTags);

                textArea.setText("");

                for (FoodItem foodItem : this.foodItems) {
                    if (selectedTags.isEmpty() || foodItem.getTags().containsAll(selectedTags)) {
                        textArea.append("Food Item: " + foodItem.getName() + "\n");
                        textArea.append("Location: " + foodItem.getLocation() + "\n");
                        textArea.append("Meal: " + foodItem.getMeal() + "\n");
                        textArea.append("Tags: " + foodItem.getTags() + "\n\n");
                    }
                }
            });

            JFrame frame = new JFrame("Menu GUI");
            frame.setSize(1200, 800);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel panel = new JPanel();
            panel.setLayout(new BorderLayout());
            JPanel filterPanel = new JPanel();

            JPanel filterContainer = new JPanel(new BorderLayout());


            filterPanel.setLayout(new GridLayout(0,3, 3, 3));
            filterContainer.add(label, BorderLayout.NORTH);
            filterContainer.add(filterPanel, BorderLayout.CENTER);


            for (String tag : availableTags) {
                JCheckBox checkBox = new JCheckBox(tag);
                filterPanel.add(checkBox);
                checkBoxes.add(checkBox);
            }

            panel.add(filterContainer, BorderLayout.EAST);

            panel.add(applyButton, BorderLayout.SOUTH);
            panel.add(scrollPane, BorderLayout.CENTER);
            frame.add(panel);
            frame.setVisible(true);
            
            

            
        });
    }
    
}
