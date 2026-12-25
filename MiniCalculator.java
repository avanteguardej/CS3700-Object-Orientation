/*
 * Joyce Keizer
 * CS 3700 - Object Orientation
 * Module 11 Assignment
 * Building Interactive Java GUIs with Swing
 */

import javax.swing.*;
import java.awt.*;

public class MiniCalculator extends JFrame {

    private final JTextField firstNumber = new JTextField();
    private final JTextField secondNumber = new JTextField();
    private final JTextField result = new JTextField();

    private final Font controlFont =
        new Font("Arial", Font.PLAIN, 14);

    public MiniCalculator() {

        // Configure the application window.
        setTitle("Mini Calculator");
        setSize(340, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(214, 217, 223));
        setContentPane(panel);

        // Create the calculator heading.
        JLabel heading = new JLabel(
            "Mini Calculator", SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.PLAIN, 24));
        heading.setForeground(Color.BLACK);
        heading.setBounds(10, 10, 300, 35);
        panel.add(heading);

        // Create the input labels and text fields.
        addLabel(panel, "Enter First Number:", 20, 75, 175);
        configureField(panel, firstNumber, 200, 75, true);

        addLabel(panel, "Enter Second Number:", 20, 130, 175);
        configureField(panel, secondNumber, 200, 130, true);

        // Create the five operation buttons.
        addButton(panel, "+", 10, 185, 40);
        addButton(panel, "-", 60, 185, 40);
        addButton(panel, "x", 110, 185, 40);
        addButton(panel, "/", 160, 185, 40);
        addButton(panel, "Rem", 210, 185, 65);

        // Create the read-only result field.
        addLabel(panel, "Result:", 65, 255, 65);
        configureField(panel, result, 135, 255, false);

        result.setForeground(Color.BLUE);
    }

    // Configure and display a label.
    private void addLabel(JPanel panel, String text,
                          int x, int y, int width) {

        JLabel label = new JLabel(text);
        label.setFont(controlFont);
        label.setForeground(Color.BLACK);
        label.setEnabled(true);
        label.setBounds(x, y, width, 28);
        panel.add(label);
    }

    // Configure a text field.
    private void configureField(JPanel panel, JTextField field,
                                int x, int y, boolean editable) {

        field.setFont(controlFont);
        field.setForeground(Color.BLACK);
        field.setBackground(Color.WHITE);
        field.setEnabled(true);
        field.setEditable(editable);
        field.setText("");
        field.setBounds(x, y, 110, 28);
        panel.add(field);
    }

    // Create a button and register its event listener.
    private void addButton(JPanel panel, String operation,
                           int x, int y, int width) {

        JButton button = new JButton(operation);
        button.setFont(controlFont);
        button.setForeground(Color.BLACK);
        button.setEnabled(true);
        button.setMargin(new Insets(2, 2, 2, 2));
        button.setBounds(x, y, width, 30);

        button.addActionListener(e -> calculate(operation));

        panel.add(button);
    }

    // Validate user input and perform the selected operation.
    private void calculate(String operation) {

        String firstText = firstNumber.getText().trim();
        String secondText = secondNumber.getText().trim();

        double first;
        double second;
        double answer;

        // Validate the first number.
        if (firstText.isEmpty()) {
            showError("The first number cannot be blank");
            return;
        }

        try {
            first = Double.parseDouble(firstText);

            if (!Double.isFinite(first)) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            showError("The first number must have only digits");
            return;
        }

        // Validate the second number.
        if (secondText.isEmpty()) {
            showError("The second number cannot be blank");
            return;
        }

        try {
            second = Double.parseDouble(secondText);

            if (!Double.isFinite(second)) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            showError("The second number must have only digits");
            return;
        }

        // Prevent division or remainder by zero.
        if ((operation.equals("/") || operation.equals("Rem"))
                && second == 0) {

            showError("Cannot divide by zero, change the second number");
            return;
        }

        // Perform the selected mathematical operation.
        switch (operation) {

            case "+":
                answer = first + second;
                break;

            case "-":
                answer = first - second;
                break;

            case "x":
                answer = first * second;
                break;

            case "/":
                answer = first / second;
                break;

            case "Rem":
                answer = first % second;
                break;

            default:
                return;
        }

        // Display the calculated result.
        result.setText(new java.text.DecimalFormat("0.##########").format(answer));
    }

    // Display an error message in a dialog box.
    private void showError(String message) {

        result.setText("");

        JOptionPane.showMessageDialog(
            this,
            message,
            "Input Error",
            JOptionPane.ERROR_MESSAGE
        );
    }

    // Launch the GUI on the Swing event dispatch thread.
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MiniCalculator().setVisible(true);
        });
    }
}