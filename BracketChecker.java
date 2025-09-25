import java.util.Stack;

public class BracketChecker {

    public static boolean isWellFormed(String expr) {
        Stack<Character> stack = new Stack<>();

        for (char c : expr.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            }
            else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char left = stack.pop();
                if (!isMatching(left, c)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    private static boolean isMatching(char left, char right) {
        return (left == '(' && right == ')') ||
                (left == '[' && right == ']') ||
                (left == '{' && right == '}');
    }

    public static void main(String[] args) {
        String[] tests = {
                "s * (s - a) * (s - b) * (s - c)",
                "(- b + (b2 - 4*a*c)^0.5) / 2*a",
                "s * (s - a) * (s - b * (s - c)",
                "s * (s - a) * s - b) * (s - c)",
                "(- b + (b^2 - 4*a*c)^(0.5/ 2*a))"
        };

        for (String expr : tests) {
            System.out.println(expr + "  →  " + (isWellFormed(expr) ? "Well" : "Not well"));
        }
    }
}
