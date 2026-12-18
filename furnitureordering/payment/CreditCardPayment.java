/*
 * Joyce Keizer
 * CS 3700 - Object Orientation
 * Application Development Project
 * Furniture Ordering System
 * Credit Card Payment
 */

package furnitureordering.payment;

// Implements the Payment interface for credit card transactions.
public class CreditCardPayment implements Payment {

    @Override
    public boolean processPayment(double amount) {

        // Validate the payment amount.
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid payment amount.");
            return false;
        }

        // Simulate a successful credit card transaction.
        System.out.printf(
            "Credit card payment of $%.2f approved.%n", amount
        );

        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "Credit Card";
    }
}