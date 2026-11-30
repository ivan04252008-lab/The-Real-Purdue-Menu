package edu.purdue.ivan;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;

public class App 
{
    public static void main( String[] args ) throws IOException
    {
        // create a new instance of the MenuGUI class and pass in an empty ArrayList of FoodItem objects
        System.out.println("Program started");
        new MenuGUI(new ArrayList<>());
    }
    // Create a method to fetch the menu data from the Purdue Dining API
    public static ArrayList<FoodItem> fetchMenu (
        String location, int year, int month, int day) throws IOException, InterruptedException {
        
        // Construct the URL for the API request
        String url = "https://api.hfs.purdue.edu/menus/v2/locations/" +
            location + "/" + year + "-" +
            String.format("%02d", month) +
            "-" + String.format("%02d", day);
        // Create an HttpClient to send the request
        HttpClient client = HttpClient.newHttpClient();
        // The request being send
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .GET()
            .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        ArrayList<FoodItem> foodItems = new ArrayList<>();
        // Create an ObjectMapper to parse the JSON response
        ObjectMapper objectMapper = new ObjectMapper();
        // Parse the JSON response into a JsonNode object
        JsonNode root = objectMapper.readTree(response.body());

        JsonNode locationNode = root.get("Location");
        JsonNode meals = root.get("Meals");
        // Loops through the entire response from the API to extract Items and 
        for (int i = 0; i < meals.size(); i++) {
            JsonNode meal = meals.get(i);
            JsonNode mealName = meal.get("Name");
            // Loop through the stations and items to extract the relevant information
            for (int j = 0; j < meal.get("Stations").size(); j++) {
                JsonNode station = meal.get("Stations").get(j);
                JsonNode stationName = station.get("Name");
                // Loop through the items to extract the relevant information
                for (int k = 0; k < station.get("Items").size(); k++) {
                    JsonNode item = station.get("Items").get(k);
                    JsonNode itemName = item.get("Name");
                    // Create a list to hold the tags for the food item
                    ArrayList<String> tags = new ArrayList<>();
                    System.out.println(itemName.asText());
                    System.out.println("Allergens: ");

                    JsonNode allergens = item.get("Allergens");
                    // Check if allergens is not null and is an array before iterating
                    if (allergens != null && allergens.isArray()) {
                        for (int l = 0; l < allergens.size(); l++) {
                            JsonNode allergen = allergens.get(l);
                            String allergenName = allergen.get("Name").asText();
                            boolean enabled = allergen.get("Value").asBoolean();
                            // Allergen is enabled if the value is true, meaning the food item contains that allergen
                            // Add the allergen name to the tags list if it is enabled
                            if (enabled) {
                                tags.add(allergenName);
                            }
                        }
                    } else {
                        // Placeholder for when allergens is null or not an array
                        
                    }
                    // Create a new FoodItem object and add it to the foodItems list
                    foodItems.add(new FoodItem(itemName.asText(), locationNode.asText(), mealName.asText(), tags));
                }
            }
        }
        // Returns the food item list
        return foodItems;
    }
}

