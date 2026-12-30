/*
 * Joyce Keizer
 * CS 3700 - Object Orientation
 * Application Development Project
 * Furniture Ordering System
 * Updated for Module 12
 */

package furnitureordering.model;

public class Furniture {

    // Final attributes cannot be reassigned after initialization.
    private final int productId;
    private final String name;
    private final String category;
    private final double price;

    // Constructor initializes furniture information.
    public Furniture(int productId, String name,
                     String category, double price) {

        // Validate that the price is finite and non-negative.
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException(
                "Price must be a finite, non-negative number."
            );
        }

        this.productId = productId;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    // Getter methods
    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    // Displays furniture details.
    public void displayFurniture() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Category: " + category);
        System.out.printf("Price: $%.2f%n", price);
    }
}