import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;

public class SimpleCalculator extends JFrame implements ActionListener {

    private JTextField display;
    private JLabel expression;

    private double num1 = 0;
    private String operator = "";
    private boolean newNumber = true;

    private final Color BACKGROUND = new Color(25, 25, 35);
    private final Color DISPLAY_BG = new Color(35, 35, 48);
    private final Color NUMBER_COLOR = new Color(55, 55, 72);
    private final Color OPERATOR_COLOR = new Color(255, 149, 0);
    private final Color SPECIAL_COLOR = new Color(90, 90, 110);

    private final DecimalFormat format = new DecimalFormat("0.##########");

    public SimpleCalculator() {

        setTitle("Modern Calculator");
        setSize(360, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout(12, 12));

        // Display panel
        JPanel displayPanel = new JPanel();
        displayPanel.setLayout(new BorderLayout(5, 15));
        displayPanel.setBackground(DISPLAY_BG);
        displayPanel.setBorder(BorderFactory.createEmptyBorder(25, 15, 20, 15));

        expression = new JLabel(" ");
        expression.setFont(new Font("Arial", Font.PLAIN, 17));
        expression.setForeground(Color.LIGHT_GRAY);
        expression.setHorizontalAlignment(SwingConstants.RIGHT);

        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 38));
        display.setForeground(Color.WHITE);
        display.setBackground(DISPLAY_BG);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBorder(null);
        display.setEditable(false);

        displayPanel.add(expression, BorderLayout.NORTH);
        displayPanel.add(display, BorderLayout.CENTER);

        add(displayPanel, BorderLayout.NORTH);

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 10, 10));
        buttonPanel.setBackground(BACKGROUND);
        buttonPanel.setBorder(
            BorderFactory.createEmptyBorder(5, 15, 15, 15)
        );

        String[] buttons = {
            "C", "⌫", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "+/-", "0", ".", "="
        };

        for (String text : buttons) {

            JButton button = new JButton(text);

            button.setFont(new Font("Arial", Font.BOLD, 21));
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setOpaque(true);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));

            if ("0123456789.".contains(text) && text.length() == 1) {
                button.setBackground(NUMBER_COLOR);
                button.setForeground(Color.WHITE);

            } else if (text.equals("=")) {
                button.setBackground(new Color(0, 180, 120));
                button.setForeground(Color.WHITE);

            } else if (text.equals("C") || text.equals("⌫")
                    || text.equals("%") || text.equals("+/-")) {
                button.setBackground(SPECIAL_COLOR);
                button.setForeground(Color.WHITE);

            } else {
                button.setBackground(OPERATOR_COLOR);
                button.setForeground(Color.WHITE);
            }

            button.addActionListener(this);
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();

        if (command.matches("[0-9]")) {

            if (newNumber) {
                display.setText(command);
                newNumber = false;
            } else if (display.getText().length() < 15) {
                if (display.getText().equals("0")) {
                    display.setText(command);
                } else {
                    display.setText(display.getText() + command);
                }
            }

        } else if (command.equals(".")) {

            if (newNumber) {
                display.setText("0.");
                newNumber = false;
            } else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }

        } else if (command.equals("C")) {

            clear();

        } else if (command.equals("⌫")) {

            if (!newNumber) {
                String value = display.getText();

                if (value.length() > 1) {
                    display.setText(value.substring(0, value.length() - 1));
                } else {
                    display.setText("0");
                }
            }

        } else if (command.equals("+/-")) {

            double value = Double.parseDouble(display.getText());

            if (value != 0) {
                display.setText(format.format(-value));
            }

        } else if (command.equals("%")) {

            double value = Double.parseDouble(display.getText());

            display.setText(format.format(value / 100));
            newNumber = true;

        } else if (command.equals("=")) {

            calculate();

        } else {

            try {

                num1 = Double.parseDouble(display.getText());
                operator = command;

                expression.setText(format.format(num1) + " " + operator);
                newNumber = true;

            } catch (Exception ex) {
                clear();
            }
        }
    }

    private void calculate() {

        if (operator.isEmpty()) {
            return;
        }

        try {

            double num2 = Double.parseDouble(display.getText());
            double result = 0;

            switch (operator) {

                case "+":
                    result = num1 + num2;
                    break;

                case "-":
                    result = num1 - num2;
                    break;

                case "*":
                    result = num1 * num2;
                    break;

                case "/":

                    if (num2 == 0) {
                        display.setText("Cannot divide by zero");
                        expression.setText("Error");
                        operator = "";
                        newNumber = true;
                        return;
                    }

                    result = num1 / num2;
                    break;
            }

            expression.setText(
                format.format(num1) + " " + operator + " "
                + format.format(num2) + " ="
            );

            display.setText(format.format(result));

            operator = "";
            newNumber = true;

        } catch (Exception ex) {

            display.setText("Error");
            operator = "";
            newNumber = true;
        }
    }

    private void clear() {

        display.setText("0");
        expression.setText(" ");
        num1 = 0;
        operator = "";
        newNumber = true;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new SimpleCalculator();
        });
    }
}