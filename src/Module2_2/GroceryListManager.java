package Module2_2;

import java.util.ArrayList;
import java.util.HashMap;


public class GroceryListManager {

    private ArrayList<String> groceryList = new ArrayList<>(); // for task 1
    private HashMap<String, Double> groceryMap = new HashMap<>(); // for task 2
    private HashMap<String, HashMap<String, Double>> categoryMap = new HashMap<>(); // for task 3

    // add method
    public void addItem(String item) {
        groceryList.add(item);
    }

    public void removeItem(String item) {
        groceryList.remove(item);
    }

    public void displayList() {
        for (int i =0; i<groceryList.size(); i++) {
            System.out.println(groceryList.get(i));
        }
    }

    public boolean checkItem(String item) {
        return groceryList.contains(item);
    }

    //add method add item and cost (task2)
    public void addItem(String item, double cost) {
        groceryMap.put(item, cost);
    }

    //add method calculate total cost (task2)
    public double calculateTotalCost() {
        double total = 0;
        for (double cost : groceryMap.values()) {
            total += cost;
        }
        return total;
    }

    // add method to add item with category (task3)
    public void addItem(String item, double cost, String category) {
        // check if category exists
        if (!categoryMap.containsKey(category)) {
            categoryMap.put(category, new HashMap<>());
        }
        // add item to the category
        categoryMap.get(category).put(item, cost);
    }

    // add method to display items by category (task3)
    public void displayItemsByCategory(String category) {
        if (categoryMap.containsKey(category)) { // check if category exists

            System.out.println("Items in category " + category + ":");
            // go through all items by key name
            for (String item : categoryMap.get(category).keySet()) {
                // display
                System.out.println(item + " $" + categoryMap.get(category).get(item));
            }
        } else {
            System.out.println("No items found in category " + category);
        }
    }

    //main method

    public static void main (String[] args) {
        GroceryListManager myList = new GroceryListManager();

        // add items
        myList.addItem("ice cream", 3.99);
        myList.addItem("flower", 2.69);
        myList.addItem("buldak noodle", 2.49);
        myList.addItem("milk", 2.05);

        //display list
        System.out.println("Here are your grocery items:");
        myList.displayList();

        //check items
        System.out.println("Is ice cream in the list? " + myList.checkItem("ice cream"));
        System.out.println("Is flower in the list? " + myList.checkItem("flower"));
        
        //remove items
        myList.removeItem("flower");
        System.out.println("Here are your grocery items after removing flower:");

        //display the updated list
        myList.displayList();

        //calculate total cost
        System.out.println("Total cost of grocery items: " + myList.calculateTotalCost());

        // add items with categories
        myList.addItem("ice cream", 3.99, "Dessert");
        myList.addItem("flower", 2.69, "Decoration");
        myList.addItem("buldak noodle", 2.49, "Food");
        myList.addItem("bread", 2.99, "Food");
    }
}
