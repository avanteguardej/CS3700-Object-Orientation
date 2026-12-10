
/*
 * Joyce Keizer
 * CS 3700 - Object Orientation
 * Application Development Project
 * Furniture Ordering System
 * Updated for Module 9
 */
package furnitureordering.model;
public class Customer {

    // Final attributes cannot be reassigned.
    private final int customerId;
    private final String name;
    private final String email;

    // Shipping address remains changeable.
    private String shippingAddress;

    // Constructor initializes customer information.
    public Customer(int customerId, String name,
                    String email, String shippingAddress) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.shippingAddress = shippingAddress;
    }

    // Getter methods.
    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    // Updates the customer's shipping address.
    public void updateShippingAddress(String newAddress) {
        this.shippingAddress = newAddress;
    }

    // Displays customer information.
    public void displayCustomer() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Shipping Address: " + shippingAddress);
    }
}
