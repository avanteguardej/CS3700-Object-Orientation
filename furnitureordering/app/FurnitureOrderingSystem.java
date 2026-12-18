/*
 * Joyce Keizer
 * CS 3700 - Object Orientation
 * Application Development Project
 * Furniture Ordering System
 */

package furnitureordering.app;

import furnitureordering.model.*;
import furnitureordering.payment.*;

public class FurnitureOrderingSystem {

    public static void main(String[] args) {

        // Create furniture products.
        Furniture sofa = new Furniture(
            101, "Velvet Sofa", "Living Room", 1299.99
        );

        Furniture table = new Furniture(
            102, "Oak Dining Table", "Dining Room", 799.99
        );

        Furniture chair = new Furniture(
            103, "Dining Chair", "Dining Room", 149.99
        );

        // Create a customer.
        Customer customer = new Customer(
            1001,
            "Jane Smith",
            "jane.smith@example.com",
            "123 Main Street, Detroit, MI"
        );

        // Create an order for the customer.
        Order order = new Order(5001, customer);

        // Add furniture items and quantities.
        order.addItem(new OrderItem(sofa, 1));
        order.addItem(new OrderItem(table, 1));
        order.addItem(new OrderItem(chair, 4));

        // Display the complete order.
        order.displayOrder();

        // Retrieve the calculated order total.
        double orderTotal = order.calculateTotal();

        // Demonstrate polymorphism using the Payment interface.
        Payment[] paymentMethods = {
            new CreditCardPayment(),
            new PayPalPayment(),
            new GiftCardPayment(3000.00),
            new GiftCardPayment(500.00)
        };

        System.out.println("\nSIMULATED PAYMENT OPTIONS");
        System.out.println("-----------------------------");

        // Demonstrate each payment option independently.
        for (Payment payment : paymentMethods) {

            System.out.println(
                "\nPayment Method: " + payment.getPaymentMethod()
            );

            boolean successful = payment.processPayment(orderTotal);

            System.out.println(
                "Payment Status: " +
                (successful ? "Successful" : "Declined")
            );
        }
    }
}
