import java.util.Scanner;

public class RpnCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter RPN expression (e.g. 3 4 + 2 *):");
        String expr = sc.nextLine();

        Stack<Double> stack = new ArrayStack<>(100);

        String[] tokens = expr.trim().split("\\s+");

        for (int i = 0; i < tokens.length; i++) {
            String t = tokens[i];

            if (isOperator(t)) {

                // improvement 1: check enough operands
                if (stack.size() < 2) {
                    System.out.println("Error: Not enough operands for operator " + t);
                    return;
                }

                double b = stack.pop();
                double a = stack.pop();

                // improvement 2: division by zero check
                if (t.equals("/") && b == 0) {
                    System.out.println("Error: Division by zero");
                    return;
                }

                double result = 0;

                if (t.equals("+")) result = a + b;
                else if (t.equals("-")) result = a - b;
                else if (t.equals("*")) result = a * b;
                else if (t.equals("/")) result = a / b;
                else if (t.equals("^")) result = Math.pow(a, b);

                stack.push(result);

            } else if (isNumber(t)) {
                // improvement 3: only parse if it looks like a number
                stack.push(Double.parseDouble(t));
            } else {
                // improvement 4: unknown token
                System.out.println("Error: Unknown token " + t);
                return;
            }
        }

        // improvement 5: final stack must contain exactly one result
        if (stack.size() != 1) {
            System.out.println("Error: Malformed expression (leftover values in stack)");
            return;
        }

        System.out.println("Result: " + stack.pop());
    }

    private static boolean isOperator(String t) {
        return t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/") || t.equals("^");
    }

    // number check
    // learned from MACO module (regex)
    private static boolean isNumber(String t) {
        return t.matches("-?\\d+(\\.\\d+)?");
    }
}
