package edu.purdue.ivan;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;

import org.junit.Test;

/**
 * Unit test for simple App.
 */
public class AppTest 
{
    /**
     * Rigorous Test :-)
     */
    @Test
    public void theName()
    {
        ArrayList<String> tags = new ArrayList<>();
        tags.add("Eggs");
        tags.add("Dairy");
        FoodItem foodItem = new FoodItem("Scrambled Eggs", "Earhart", "Breakfast", tags);
        assertEquals("Scrambled Eggs", foodItem.getName());
        assertEquals("Earhart", foodItem.getLocation());
        assertEquals("Breakfast", foodItem.getMeal());
        assertEquals(2, foodItem.getTags().size());
    }
}
