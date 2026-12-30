/*
 * Joyce Keizer
 * CS 3700 - Object Orientation
 * Application Development Project
 * Furniture Ordering System
 * Updated for Module 12
 */

package furnitureordering.model;

public class Customer {

    // Final attributes cannot be reassigned.
    private final int customerId;
    private final String name;
    private final String email;

    // Shipping address remains changeable.
    private String shippingAddress;

    // Constructor initializes and validates customer information.
    public Customer(int customerId, String name,
                    String email, String shippingAddress) {

        if (customerId <= 0) {
            throw new IllegalArgumentException(
                "Customer ID must be positive."
            );
        }

        validateText(name, "Customer name");
        validateText(email, "Email");
        validateText(shippingAddress, "Shipping address");

        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.shippingAddress = shippingAddress;
    }

    // Validates required text fields.
    private static void validateText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                fieldName + " cannot be blank."
            );
        }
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

    // Validates and updates the customer's shipping address.
    public void updateShippingAddress(String newAddress) {
        validateText(newAddress, "Shipping address");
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