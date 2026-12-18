/*
 * Joyce Keizer
 * CS 3700 - Object Orientation
 * Application Development Project
 * Furniture Ordering System
 * Gift Card Payment
 */

package furnitureordering.payment;

// Implements the Payment interface for gift card transactions.
public class GiftCardPayment implements Payment {

    private double balance;

    // Initialize the gift card balance.
    public GiftCardPayment(double balance) {
        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Invalid gift card balance.");
        }

        this.balance = balance;
    }

    @Override
    public boolean processPayment(double amount) {

        // Validate the payment amount.
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid payment amount.");
            return false;
        }

        // Check whether sufficient funds are available.
        if (amount > balance) {
            System.out.println("Gift card payment declined: insufficient funds.");
            return false;
        }

        // Deduct the payment from the available balance.
        balance -= amount;

        System.out.printf(
            "Gift card payment of $%.2f approved.%n", amount
        );

        System.out.printf(
            "Remaining gift card balance: $%.2f%n", balance
        );

        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "Gift Card";
    }

    // Return the remaining gift card balance.
    public double getBalance() {
        return balance;
    }
}