
// BasicCalculator.java
import javax.swing.*;

public class BasicCalculator extends Calculator {
    public BasicCalculator() {
        super();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton source = (JButton) e.getSource();
        String buttonText = source.getText();

        if (buttonText.equals("C")) {
            textField.setText("");
            num1 = num2 = result = 0;
            operator = ' ';
        } else if (buttonText.matches("[0-9]")) {
            textField.setText(textField.getText() + buttonText);
        } else if (buttonText.equals("+") || buttonText.equals("-") || buttonText.equals("*")
                || buttonText.equals("/")) {
            num1 = Double.parseDouble(textField.getText());
            operator = buttonText.charAt(0);
            textField.setText("");
        } else if (buttonText.equals("=")) {
            num2 = Double.parseDouble(textField.getText());
            result = calculate(num1, num2, operator);
            textField.setText(String.valueOf(result));
            num1 = result;
        }
    }
}
