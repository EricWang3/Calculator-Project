
// CalculatorRunner.java
import java.util.*;

public class CalculatorRunner {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Choose a calculator to run:\n1: Calculator\n2: Basic Calculator");
        String s = in.nextLine();

        if (s.equals("1")) {
            new Calculator();
        }

        else if (s.equals("2")) {
            new BasicCalculator();
        }

    }
}
