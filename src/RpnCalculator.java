import java.util.Scanner;

public class RpnCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter RPN expression (e.g. 3 4 + 2 *):");
        String expr = sc.nextLine();

        System.out.println("Enable trace mode? (yes/no)");
        boolean trace = sc.nextLine().equalsIgnoreCase("yes");

        Stack<Double> stack = new ArrayStack<>(100);

        String[] tokens = expr.trim().split("\\s+");

        for (int i = 0; i < tokens.length; i++) {
            String t = tokens[i];

            if (isOperator(t)) {

                if (stack.size() < 2) {
                    System.out.println("Error: Not enough operands for operator " + t);
                    return;
                }

                double b = stack.pop();
                double a = stack.pop();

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

                if (trace) {
                    System.out.println("Token: " + t +
                            " | a=" + a +
                            " b=" + b +
                            " -> push " + result +
                            " | stack size=" + stack.size());
                }

            } else if (isNumber(t)) {

                stack.push(Double.parseDouble(t));

                if (trace) {
                    System.out.println("Token: " + t +
                            " -> push " + t +
                            " | stack size=" + stack.size());
                }

            } else {
                System.out.println("Error: Unknown token " + t);
                return;
            }
        }

        if (stack.size() != 1) {
            System.out.println("Error: Malformed expression (leftover values in stack)");
            return;
        }

        System.out.println("Result: " + stack.pop());
    }

    private static boolean isOperator(String t) {
        return t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/") || t.equals("^");
    }

    private static boolean isNumber(String t) {
        return t.matches("-?\\d+(\\.\\d+)?");
    }
}