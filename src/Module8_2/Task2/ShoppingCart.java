package Task2;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    //store item names as keys with prices as value
    private Map<String, Double> items;

    public ShoppingCart() {
        this.items = new HashMap<>();
    }

    // add item and price to the cart
    public void addItem(String name, double price) {
        items.put(name, price);
    }

    // remove an item from the cart by the name
    public void removeItem(String name) {
        items.remove(name);
    }

    // return the number of items currently in the cart
    public int getItemCount() {
        return items.size();
    }

    // calculate the total cost in the cart
    public double calculateTotal() {
        double total = 0.0;
        for (double price : items.values()) {
            total += price;
        }
        return total;
    }
}