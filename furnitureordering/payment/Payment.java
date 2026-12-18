/*
 * Joyce Keizer
 * CS 3700 - Object Orientation
 * Application Development Project
 * Furniture Ordering System
 * Payment Interface
 */

package furnitureordering.payment;

// Defines the contract that all payment classes must follow.
public interface Payment {

    // Processes a simulated payment for the specified amount.
    boolean processPayment(double amount);

    // Returns the name of the payment method.
    String getPaymentMethod();
}