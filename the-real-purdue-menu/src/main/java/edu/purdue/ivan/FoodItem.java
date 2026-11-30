package edu.purdue.ivan;
import java.util.ArrayList;
// Class to allow creation of objects to retrieve name, location, meal, and tags
public class FoodItem {
    private String name;
    private String location;
    private String meal;
    private ArrayList<String> tags;

    public FoodItem(String name, String location, String meal, ArrayList<String> tags) {
        this.name = name;
        this.location = location;
        this.meal = meal;
        this.tags = tags;
    }

    public String getName() {
        return this.name;
    }

    public String getLocation() {
        return this.location;
    }

    public String getMeal() {
        return this.meal;
    }
    public ArrayList<String> getTags() {
        return this.tags;
    }

    
}
