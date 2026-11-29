package edu.purdue.ivan;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws IOException
    {
        System.out.println("Program started");
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://api.hfs.purdue.edu/menus/v2/locations/Earhart/2026-11-30"))
            .GET()
            .build();
        HttpResponse<String> response = null;
        try {
            System.out.println("Sending request");
            response = client.send(request,
                HttpResponse.BodyHandlers.ofString());
            System.out.println("Status Code: " + response.statusCode());
            System.out.println("Response Body: " + response.body());
            System.out.println("Request sent successfully.");
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
        
        ObjectMapper objectMapper = new ObjectMapper();

        JsonNode root = objectMapper.readTree(response.body());
        JsonNode meals = root.get("Meals");
        for (int i = 0; i < meals.size(); i++) {
            JsonNode meal = meals.get(i);
            JsonNode mealName = meal.get("Name");
            for (int j = 0; j < meal.get("Stations").size(); j++) {
                JsonNode station = meal.get("Stations").get(j);
                JsonNode stationName = station.get("Name");
                for (int k = 0; k < station.get("Items").size(); k++) {
                    JsonNode item = station.get("Items").get(k);
                    JsonNode itemName = item.get("Name");
                    System.out.println(itemName.asText());
                    System.out.println("Allergens: ");

                    JsonNode allergens = item.get("Allergens");

                    if (allergens != null && allergens.isArray()) {
                        for (int l = 0; l < allergens.size(); l++) {
                            JsonNode allergen = allergens.get(l);
                            String allergenName = allergen.get("Name").asText();
                            boolean enabled = allergen.get("Value").asBoolean();
                            if (enabled) {
                                System.out.println(allergenName);
                            }
                        }
                    } else {
                        System.out.println("No allergens information available.");
                    }
                }
            }
        }

    }
}
