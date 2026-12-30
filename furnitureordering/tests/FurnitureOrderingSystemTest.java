/*
 * Joyce Keizer
 * CS 3700 - Object Orientation
 * Application Development Project
 * Furniture Ordering System - JUnit Tests
 * Updated for Module 12
 */

package furnitureordering.tests;

import furnitureordering.model.*;
import furnitureordering.payment.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class FurnitureOrderingSystemTest {

    // Original furniture and order tests.

    @Test
    public void testFurniturePrice() {
        Furniture sofa = new Furniture(
            101, "Velvet Sofa", "Living Room", 1299.99
        );

        assertEquals(1299.99, sofa.getPrice(), 0.001);
    }

    @Test
    public void testNegativeFurniturePrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Furniture(101, "Sofa", "Living Room", -100.00);
        });
    }

    @Test
    public void testOrderItemSubtotal() {
        Furniture chair = new Furniture(
            103, "Dining Chair", "Dining Room", 149.99
        );

        OrderItem item = new OrderItem(chair, 4);

        assertEquals(599.96, item.calculateSubtotal(), 0.001);
    }

    @Test
    public void testInvalidQuantity() {
        Furniture chair = new Furniture(
            103, "Dining Chair", "Dining Room", 149.99
        );

        assertThrows(IllegalArgumentException.class, () -> {
            new OrderItem(chair, 0);
        });
    }

    @Test
    public void testOrderTotal() {
        Customer customer = new Customer(
            1001, "Jane Smith",
            "jane.smith@example.com",
            "123 Main Street"
        );

        Order order = new Order(5001, customer);

        Furniture sofa = new Furniture(
            101, "Velvet Sofa", "Living Room", 1299.99
        );

        Furniture table = new Furniture(
            102, "Oak Dining Table", "Dining Room", 799.99
        );

        Furniture chair = new Furniture(
            103, "Dining Chair", "Dining Room", 149.99
        );

        order.addItem(new OrderItem(sofa, 1));
        order.addItem(new OrderItem(table, 1));
        order.addItem(new OrderItem(chair, 4));

        // Independently verified total:
        // 1299.99 + 799.99 + (149.99 * 4) = 2699.94
        assertEquals(2699.94, order.calculateTotal(), 0.001);
    }

    @Test
    public void testEmptyOrderTotal() {
        Customer customer = new Customer(
            1001, "Jane Smith",
            "jane.smith@example.com",
            "123 Main Street"
        );

        Order order = new Order(5001, customer);

        assertEquals(0.0, order.calculateTotal(), 0.001);
    }

    @Test
    public void testCustomerAddressUpdate() {
        Customer customer = new Customer(
            1001, "Jane Smith",
            "jane.smith@example.com",
            "123 Main Street"
        );

        customer.updateShippingAddress("456 Oak Avenue");

        assertEquals(
            "456 Oak Avenue",
            customer.getShippingAddress()
        );
    }

    @Test
    public void testNullOrderItem() {
        Customer customer = new Customer(
            1001, "Jane Smith",
            "jane.smith@example.com",
            "123 Main Street"
        );

        Order order = new Order(5001, customer);

        assertThrows(IllegalArgumentException.class, () -> {
            order.addItem(null);
        });
    }

    // Module 10 - Payment interface and polymorphism tests.

    @Test
    public void testCreditCardPayment() {
        Payment payment = new CreditCardPayment();

        assertTrue(payment.processPayment(2699.94));
        assertEquals("Credit Card", payment.getPaymentMethod());
    }

    @Test
    public void testPayPalPayment() {
        Payment payment = new PayPalPayment();

        assertTrue(payment.processPayment(2699.94));
        assertEquals("PayPal", payment.getPaymentMethod());
    }

    @Test
    public void testGiftCardPayment() {
        GiftCardPayment payment = new GiftCardPayment(3000.00);

        assertTrue(payment.processPayment(2699.94));
        assertEquals("Gift Card", payment.getPaymentMethod());

        // 3000.00 - 2699.94 = 300.06
        assertEquals(300.06, payment.getBalance(), 0.001);
    }

    @Test
    public void testInsufficientGiftCardBalance() {
        GiftCardPayment payment = new GiftCardPayment(500.00);

        assertFalse(payment.processPayment(2699.94));

        // A declined payment must not change the balance.
        assertEquals(500.00, payment.getBalance(), 0.001);
    }

    @Test
    public void testInvalidGiftCardBalance() {
        assertThrows(IllegalArgumentException.class, () -> {
            new GiftCardPayment(-100.00);
        });
    }

    @Test
    public void testNegativePaymentAmount() {
        Payment[] payments = {
            new CreditCardPayment(),
            new PayPalPayment(),
            new GiftCardPayment(3000.00)
        };

        for (Payment payment : payments) {
            assertFalse(payment.processPayment(-100.00));
        }
    }

    @Test
    public void testZeroPaymentAmount() {
        Payment[] payments = {
            new CreditCardPayment(),
            new PayPalPayment(),
            new GiftCardPayment(3000.00)
        };

        for (Payment payment : payments) {
            assertFalse(payment.processPayment(0.00));
        }
    }

    @Test
    public void testNonFinitePaymentAmount() {
        Payment[] payments = {
            new CreditCardPayment(),
            new PayPalPayment(),
            new GiftCardPayment(3000.00)
        };

        for (Payment payment : payments) {
            assertFalse(payment.processPayment(Double.NaN));
            assertFalse(payment.processPayment(Double.POSITIVE_INFINITY));
            assertFalse(payment.processPayment(Double.NEGATIVE_INFINITY));
        }
    }

    @Test
    public void testPaymentPolymorphism() {

        // Different objects are accessed through the same interface.
        Payment[] payments = {
            new CreditCardPayment(),
            new PayPalPayment(),
            new GiftCardPayment(3000.00),
            new GiftCardPayment(500.00)
        };

        boolean[] expectedResults = {
            true, true, true, false
        };

        // The appropriate implementation is selected at runtime.
        for (int i = 0; i < payments.length; i++) {
            assertEquals(
                expectedResults[i],
                payments[i].processPayment(2699.94)
            );
        }
    }

    // Module 12 - Expanded validation and boundary testing.

    @Test
    public void testNonFiniteFurniturePrice() {
        double[] invalidPrices = {
            Double.NaN,
            Double.POSITIVE_INFINITY,
            Double.NEGATIVE_INFINITY
        };

        for (double price : invalidPrices) {
            assertThrows(IllegalArgumentException.class, () -> {
                new Furniture(101, "Sofa", "Living Room", price);
            });
        }
    }

    @Test
    public void testZeroFurniturePrice() {
        Furniture furniture = new Furniture(
            101, "Promotional Chair", "Dining Room", 0.00
        );

        assertEquals(0.00, furniture.getPrice(), 0.001);
    }

    @Test
    public void testInvalidCustomerId() {
        int[] invalidIds = {0, -1};

        for (int id : invalidIds) {
            assertThrows(IllegalArgumentException.class, () -> {
                new Customer(
                    id, "Jane Smith",
                    "jane.smith@example.com",
                    "123 Main Street"
                );
            });
        }
    }

    @Test
    public void testInvalidCustomerName() {
        String[] invalidNames = {null, "", "   "};

        for (String name : invalidNames) {
            assertThrows(IllegalArgumentException.class, () -> {
                new Customer(
                    1001, name,
                    "jane.smith@example.com",
                    "123 Main Street"
                );
            });
        }
    }

    @Test
    public void testInvalidCustomerEmail() {
        String[] invalidEmails = {null, "", "   "};

        for (String email : invalidEmails) {
            assertThrows(IllegalArgumentException.class, () -> {
                new Customer(
                    1001, "Jane Smith",
                    email, "123 Main Street"
                );
            });
        }
    }

    @Test
    public void testInvalidShippingAddress() {
        String[] invalidAddresses = {null, "", "   "};

        for (String address : invalidAddresses) {
            assertThrows(IllegalArgumentException.class, () -> {
                new Customer(
                    1001, "Jane Smith",
                    "jane.smith@example.com",
                    address
                );
            });
        }
    }

    @Test
    public void testInvalidAddressUpdate() {
        Customer customer = new Customer(
            1001, "Jane Smith",
            "jane.smith@example.com",
            "123 Main Street"
        );

        String[] invalidAddresses = {null, "", "   "};

        for (String address : invalidAddresses) {
            assertThrows(IllegalArgumentException.class, () -> {
                customer.updateShippingAddress(address);
            });

            // Invalid updates must preserve the original address.
            assertEquals(
                "123 Main Street",
                customer.getShippingAddress()
            );
        }
    }

    @Test
    public void testInvalidOrderId() {
        Customer customer = new Customer(
            1001, "Jane Smith",
            "jane.smith@example.com",
            "123 Main Street"
        );

        int[] invalidIds = {0, -1};

        for (int id : invalidIds) {
            assertThrows(IllegalArgumentException.class, () -> {
                new Order(id, customer);
            });
        }
    }

    @Test
    public void testNullCustomer() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Order(5001, null);
        });
    }

    @Test
    public void testNullFurniture() {
        assertThrows(IllegalArgumentException.class, () -> {
            new OrderItem(null, 1);
        });
    }

    @Test
    public void testNegativeQuantity() {
        Furniture chair = new Furniture(
            103, "Dining Chair", "Dining Room", 149.99
        );

        assertThrows(IllegalArgumentException.class, () -> {
            new OrderItem(chair, -1);
        });
    }

    @Test
    public void testNonFiniteGiftCardBalance() {
        double[] invalidBalances = {
            Double.NaN,
            Double.POSITIVE_INFINITY,
            Double.NEGATIVE_INFINITY
        };

        for (double balance : invalidBalances) {
            assertThrows(IllegalArgumentException.class, () -> {
                new GiftCardPayment(balance);
            });
        }
    }

    @Test
    public void testExactGiftCardBalance() {
        GiftCardPayment payment = new GiftCardPayment(100.00);

        // A payment equal to the available balance should succeed.
        assertTrue(payment.processPayment(100.00));
        assertEquals(0.00, payment.getBalance(), 0.001);

        // A subsequent payment should be declined.
        assertFalse(payment.processPayment(1.00));
        assertEquals(0.00, payment.getBalance(), 0.001);
    }
}