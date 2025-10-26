/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package shortcalculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ShortCalculator {

    // Variables for the calculator logic
    private static String currentInput = "";
    private static double result = 0;
    private static String lastOperation = "=";
    private static boolean startOfNumber = true;
    private static JTextField displayField;

    // Logic to perform the calculation
    private static void calculate(double value) {
        switch (lastOperation) {
            case "+": result += value; break;
            case "-": result -= value; break;
            case "*": result *= value; break;
            case "/": 
                if (value != 0) {
                    result /= value;
                } else {
                    displayField.setText("Error");
                    result = 0;
                    lastOperation = "=";
                }
                break;
        }
    }

    public static void main(String[] args) {
        
        // Use SwingUtilities.invokeLater for thread safety
        SwingUtilities.invokeLater(() -> {
            
            // 1. Frame Setup
            JFrame frame = new JFrame("Compact Java Calculator");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());
            frame.setSize(300, 400);

            // 2. Display Setup
            displayField = new JTextField("0");
            displayField.setFont(new Font("Arial", Font.BOLD, 30));
            displayField.setHorizontalAlignment(JTextField.RIGHT);
            displayField.setEditable(false);
            frame.add(displayField, BorderLayout.NORTH);

            // 3. Button Panel Setup
            JPanel buttonPanel = new JPanel();
            buttonPanel.setLayout(new GridLayout(5, 4, 5, 5));

            String[] labels = {
                "C", "/", "*", "-",
                "7", "8", "9", "+",
                "4", "5", "6", "=",
                "1", "2", "3", "0", "."
            };

            // 4. Button Creation and Logic Assignment
            for (String label : labels) {
                JButton button = new JButton(label);
                button.setFont(new Font("Arial", Font.BOLD, 20));
                
                // Color coding
                if (label.matches("[0-9.]")) {
                    button.setBackground(Color.LIGHT_GRAY);
                } else if (label.equals("=")) {
                    button.setBackground(Color.GREEN);
                } else {
                    button.setBackground(Color.ORANGE);
                }

                // Attach logic using an anonymous ActionListener
                button.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        String command = e.getActionCommand(); 

                        if (command.matches("[0-9.]")) {
                            // Handle Number/Decimal Input
                            if (startOfNumber) {
                                currentInput = command.equals(".") ? "0." : command;
                                startOfNumber = false;
                            } else if (command.equals(".") && !currentInput.contains(".")) {
                                currentInput += command;
                            } else if (!command.equals(".")) {
                                currentInput += command;
                            }
                        } else if (command.equals("C")) {
                            // Handle Clear
                            currentInput = "0";
                            result = 0;
                            lastOperation = "=";
                            startOfNumber = true;
                        } else {
                            // Handle Operators
                            try {
                                double value = Double.parseDouble(currentInput);
                                if (lastOperation.equals("=")) {
                                    result = value;
                                } else {
                                    calculate(value);
                                }

                                lastOperation = command;
                                startOfNumber = true;

                                // Format result display
                                String resultText = String.valueOf(result);
                                if (resultText.endsWith(".0")) {
                                    resultText = resultText.substring(0, resultText.length() - 2);
                                }
                                currentInput = resultText;

                            } catch (NumberFormatException ex) {
                                currentInput = "Error";
                                result = 0;
                                lastOperation = "=";
                                startOfNumber = true;
                            }
                        }
                        displayField.setText(currentInput);
                    }
                });

                buttonPanel.add(button);
            }

            frame.add(buttonPanel, BorderLayout.CENTER);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
