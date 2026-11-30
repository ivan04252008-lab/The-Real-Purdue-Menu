# The-Real-Purdue-Menu

Gives you information on the selected day and location's food name, meal name, food location, and food allergens and dietary preferences.

## The Problem

I want to solve the issue of needing to look at everything in the app manually to see which item has which ingredient or its nutritional value. I also want to solve the issue of not being able to look at the items from different dining halls without having to repeat the process.

## How It Works
- The user selects a Purdue dining location
- The user then selects the year, month and day they want to see in YYYY-MM-DD format
- The user selects dietary preferences or allergens using checkboxes
- The application sends an HTTP request to Purdue's HFS Dining API
- Jackson parses the JSON response and converts the menu information into FoodItem objects
- The application filters the food items based on the checkboxes
- Matching food items are shown in the text area below the selection of location and date

[View the editable Lucidchart diagram here](https://lucid.app/lucidchart/e2c9d576-c7a0-4892-b5f6-e2b0c5f47438/edit?viewport_loc=-333%2C61%2C1451%2C847%2C0_0&invitationId=inv_758c136a-5372-4f98-be6f-7646049416a9)
![System diagram](docs/Blank%20diagram.png)

## Tech Stack

- **Language:** Java 27
- **Libraries:** HttpClient, Jackson, Java Swing, Apache Maven
- **External tools:** Purdue HFS Dining API

## Setup

- Install Java JDK 27, Apache Maven, Git
- Check the version through the terminal through:
```bash
java -version
mvn -version
```
- Clone the Repository through:
```bash
git clone https://github.com/ivan04252008-lab/The-Real-Purdue-Menu.git
```
- Go inside the folder with the code through:
```bash
cd The-Real-Purdue-Menu/the-real-purdue-menu
```
- Compile the project through:
```bash
mvn clean compile
```
- Run the application through:
```bash
mvn exec:java
```
- Play around with the GUI

## Usage

- First click on the drop down that ask to select a location
- Next enter a valid date of the year from the past up to current date
- Click on any dietary preferences or allergens using the checkboxes
- Click on the "Apply Filters" button in the bottom
- Scroll through the panel in the left

- Example: click drop down and select Earhart.
- Year choose 2026, month choose 11, day choose 29
- Click the checkbox for vegan
- Scroll through the panel on the left with all the filtered results

## Roadmap

Features you haven't built yet but plan to (pull these from your
"Schedule" quadrant in the Eisenhower Matrix).

- [ ] Search for food items by name
- [ ] Display menus for seven consecutive days
- [ ] Tell when the dining halls are closed
- [ ] Track nutrition based on selected meals

## Author

Ivan Yang,[Link to my Profile](https://github.com/ivan04252008-lab)
