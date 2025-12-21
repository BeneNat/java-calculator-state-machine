import javax.swing.*;
import java.awt.*;

public class Calculator {
    public static void createAndShowGUI() {
        JFrame jf = new JFrame("Calculator");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setSize(350, 300);
        jf.setLocationRelativeTo(null);
        jf.setResizable(false);
        jf.setLayout(new BorderLayout(10, 10));

        JTextField display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jf.add(display, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 4, 10, 10));

        String[] buttons = {
                "1", "2", "3", "+",
                "4", "5", "6", "-",
                "7", "8", "9", "*",
                "0", "=", "C", "/"
        };

        int[] currentResult = {0};
        String[] currentOperator = {null};
        int[] lastOperand = {0};
        boolean[] isNewInput = {true};
        boolean[] afterEquals = {false};
        boolean[] operatorJustPressed = {false};
        boolean[] hasOperator = {false};

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.PLAIN, 20));

            button.addActionListener(e -> {
                System.out.println("[ActionListener] Button = " + text);

                String value = button.getText();

                if (value.matches("\\d")) {
                    if (isNewInput[0] || display.getText().equals("0") || display.getForeground() == Color.RED || afterEquals[0]) {
                        display.setText(value);
                        isNewInput[0] = false;
                        if (afterEquals[0]) {
                            // zaczynamy nowe równanie
                            currentOperator[0] = null;
                            currentResult[0]   = 0;
                        }
                        afterEquals[0] = false;
                    } else {
                        display.setText(display.getText() + value);
                    }
                    display.setForeground(Color.BLACK);
                    operatorJustPressed[0] = false;
                } else if (value.matches("[+\\-*/]")) {
                    int displayValue;
                    try {
                        displayValue = Integer.parseInt(display.getText());
                    } catch (NumberFormatException ex) {
                        display.setText("ERROR");
                        display.setForeground(Color.RED);
                        return;
                    }

                    if (operatorJustPressed[0]) {
                        currentOperator[0] = value;
                        return;
                    }

                    if (afterEquals[0]) {
                        currentResult[0] = displayValue;
                        afterEquals[0] = false;
                    } else if (currentOperator[0] != null && !isNewInput[0]) {
                        switch (currentOperator[0]) {
                            case "+": currentResult[0] += displayValue; break;
                            case "-": currentResult[0] -= displayValue; break;
                            case "*": currentResult[0] *= displayValue; break;
                            case "/":
                                if (displayValue == 0) {
                                    display.setText("ERROR: Division by zero");
                                    display.setForeground(Color.RED);
                                    return;
                                }
                                currentResult[0] /= displayValue; break;
                        }
                        display.setText(String.valueOf(currentResult[0]));
                    } else {
                        currentResult[0] = displayValue;
                    }

                    currentOperator[0] = value;
                    isNewInput[0] = true;
                    operatorJustPressed[0] = true;
                    afterEquals[0] = false;
                    hasOperator[0] = true;
                } else if (value.equals("=")) {
                    try {
                        int operand2;

                        if (!afterEquals[0]) {
                            operand2 = Integer.parseInt(display.getText());
                            lastOperand[0] = operand2;
                        } else {
                            operand2 = lastOperand[0];
                        }


                        int result = currentResult[0];

                        if (currentOperator[0] != null) {
                            switch (currentOperator[0]) {
                                case "+": result += operand2; break;
                                case "-": result -= operand2; break;
                                case "*": result *= operand2; break;
                                case "/":
                                    if (operand2 == 0) {
                                        display.setText("ERROR: Division by zero");
                                        display.setForeground(Color.RED);
                                        return;
                                    }
                                    result /= operand2; break;
                            }
                        } else {
                            result = operand2;
                        }

                        display.setText(String.valueOf(result));
                        currentResult[0] = result;
                        afterEquals[0] = true;
                        isNewInput[0] = true;
                        /*currentResult[0] = 0;
                        currentOperator[0] = null;
                        lastOperand[0] = 0;
                        afterEquals[0] = false;
                        isNewInput[0] = true;
                        hasOperator[0] = false;
                        operatorJustPressed[0] = false;*/
                        display.setForeground(Color.BLACK);
                    } catch (NumberFormatException ex) {
                        display.setText("ERROR");
                        display.setForeground(Color.RED);
                    }
                    operatorJustPressed[0] = false;
                } else if (value.equals("C")) {
                    currentResult[0] = 0;
                    currentOperator[0] = null;
                    lastOperand[0] = 0;
                    isNewInput[0] = true;
                    afterEquals[0] = false;
                    operatorJustPressed[0] = false;
                    hasOperator[0] = false;
                    display.setText("0");
                    display.setForeground(Color.BLACK);
                }
            });

            buttonPanel.add(button);
        }

        jf.add(buttonPanel, BorderLayout.CENTER);
        jf.setVisible(true);
    }

    public static void main(String[] args) {
        System.out.println("Starting the calculator.");

        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                createAndShowGUI();
            }
        });
    }
}
