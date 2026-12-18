/*
 * Joyce Keizer
 * CS 3700 - Object Orientation
 * Application Development Project
 * Furniture Ordering System
 * PayPal Payment
 */

package furnitureordering.payment;

// Implements the Payment interface for PayPal transactions.
public class PayPalPayment implements Payment {

    @Override
    public boolean processPayment(double amount) {

        // Validate the payment amount.
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid payment amount.");
            return false;
        }

        // Simulate a successful PayPal transaction.
        System.out.printf(
            "PayPal payment of $%.2f approved.%n", amount
        );

        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "PayPal";
    }
}
