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
import javax.swing.JComboBox;
import javax.swing.JTextField;
import java.io.IOException;


public class MenuGUI {
    private ArrayList<FoodItem> foodItems;

    public MenuGUI(ArrayList<FoodItem> foodItems) {
        // Obtain the list of food items from the App class
        this.foodItems = foodItems;

        SwingUtilities.invokeLater(() -> {
            ArrayList<String> selectedTags = new ArrayList<>();
            JLabel label = new JLabel("Dietary Preferences");
            JLabel locationLabel = new JLabel("Dining Location");

            JLabel dateLabel = new JLabel("Starting Date: (YYYY-MM-DD)");
            JTextField yearField = new JTextField(4);
            JTextField monthField = new JTextField(2);
            JTextField dayField = new JTextField(2);

            // Create a List for locations with the default option "Select a location" and the other options being the dining locations
            String[] locations = {
                "Select a location",
                "Earhart",
                "Hillenbrand",
                "Windsor",
                "Wiley",
                "Ford"
            };

            // Create a List for each dietary preference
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

            // create a JComboBox for locations
            JComboBox<String> locationBox = new JComboBox<>(locations);

            // create a List for each checkbox
            ArrayList<JCheckBox> checkBoxes = new ArrayList<>();

            // Create a JTextArea to display the filtered food items
            JTextArea textArea = new JTextArea(10, 40);
            textArea.setEditable(false);

            // Create a JScrollPane to make the JTextArea scrollable
            JScrollPane scrollPane = new JScrollPane(textArea);

            // Create a JButton to apply the filters
            JButton applyButton = new JButton("Apply Filters");

            // Add an ActionListener to the button to filter the food items based on the selected tags
            // Also filter based on the selected location from the JComboBox
            applyButton.addActionListener(e -> {
                String selectedLocation = (String) locationBox.getSelectedItem();
                selectedTags.clear();
                for (JCheckBox checkBox : checkBoxes) {
                    if (checkBox.isSelected()) {
                        selectedTags.add(checkBox.getText());
                    }
                }
                
                System.out.println("Selected Tags: " + selectedTags);
                // Checks if the location is selected
                if (selectedLocation.equals("Select a location") ) {
                    textArea.setText("No location selected. Please select a location from the dropdown menu.");
                    return;
                }
                // Checks if the date is filled out
                if (yearField.getText().isEmpty() ||
                    monthField.getText().isEmpty() ||
                    dayField.getText().isEmpty()) {
                    textArea.setText("Please enter a complete date.");
                    return;
                }

                int year;
                int month;
                int day;
                // Checks if the date is a valid date
                try {
                    year = Integer.parseInt(yearField.getText());
                    month = Integer.parseInt(monthField.getText());
                    day = Integer.parseInt(dayField.getText());
                    // Simple way of checking for dates
                    if (year < 2000 || year > 2027) {
                        textArea.setText("Invalid year. Please enter a valid year inbetween 2000 up to current year.");
                        return;
                    }

                    if (month < 1 || month > 12) {
                        textArea.setText("Invalid month. Please enter a month between 1 and 12.");
                        return;
                    }

                    if (day < 1 || day > 31) {
                        textArea.setText("Invalid day. Please enter a day between 1 and 31.");
                        return;
                    }

                } catch (NumberFormatException ex) {
                    textArea.setText("Invalid date format. Please enter numbers only.");
                    return;
                }

                // Going to create a try catch block for the items that are going to show
                try {
                    this.foodItems = App.fetchMenu(selectedLocation, year, month, day);
                } catch (IOException | InterruptedException ex) {
                    textArea.setText("Error fetching menu data. Please try again later.");
                    ex.printStackTrace();
                    return;
                }

                System.out.println("Selected Location: " + selectedLocation);
                ArrayList<String> expectedMeals = new ArrayList<>();
                expectedMeals.add("Breakfast");
                expectedMeals.add("Lunch");
                expectedMeals.add("Dinner");
                ArrayList<String> meals = new ArrayList<>();
                textArea.setText("");
                // Loop through the food items and display the ones that match the selected tags
                for (FoodItem foodItem : this.foodItems) {
                    if (foodItem.getLocation().equals(selectedLocation) && 
                        (selectedTags.isEmpty() || foodItem.getTags().containsAll(selectedTags))) {
                        if (!(meals.contains(foodItem.getMeal()))) {
                            meals.add(foodItem.getMeal());
                        }
                        textArea.append("Food Item: " + foodItem.getName() + "\n");
                        textArea.append("Location: " + foodItem.getLocation() + "\n");
                        textArea.append("Meal: " + foodItem.getMeal() + "\n");
                        textArea.append("Tags: " + foodItem.getTags() + "\n\n");
                    }
                }
                
                for (String meal : expectedMeals) {
                    if (!(meals.contains(meal))) {
                        textArea.append("No menu of your selected tags for " + meal +
                            " (if there is no selected boxes but this message still remains it means that the dining hall is closed for this meal)" + "\n");
                    }
                }
            });

            JFrame frame = new JFrame("Menu GUI");
            frame.setSize(1200, 800);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel panel = new JPanel();
            panel.setLayout(new BorderLayout());

            // Create a JPanel to hold the checkboxes
            JPanel filterPanel = new JPanel();
            // Create a JPanel to hold the filter label and checkboxes
            JPanel filterContainer = new JPanel(new BorderLayout());


            filterPanel.setLayout(new GridLayout(0,3, 3, 3));
            // Create Layout for the label to be on top of the checkboxes
            filterContainer.setLayout(new BorderLayout());
            filterContainer.add(label, BorderLayout.NORTH);
            filterContainer.add(filterPanel, BorderLayout.CENTER);

            // Add the checkboxes to the filter panel and the checkBoxes list
            for (String tag : availableTags) {
                JCheckBox checkBox = new JCheckBox(tag);
                filterPanel.add(checkBox);
                checkBoxes.add(checkBox);
            }
            // Created JPanel to be placed above for polished look
            JPanel searchPanel = new JPanel();
            searchPanel.add(locationLabel);
            searchPanel.add(locationBox);
            searchPanel.add(dateLabel);
            searchPanel.add(yearField);
            searchPanel.add(monthField);
            searchPanel.add(dayField);
            
            // Polish look with the BorderLayout
            panel.add(filterContainer, BorderLayout.EAST);
            panel.add(searchPanel, BorderLayout.NORTH);

            panel.add(applyButton, BorderLayout.SOUTH);
            panel.add(scrollPane, BorderLayout.CENTER);
            frame.add(panel);
            frame.setVisible(true);
            
            

            
        });
    }
    
}
