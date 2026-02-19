import java.util.*;

public class Infixpostfix {
    static int priority(char c) {
        if (c == '^')
            return 3;
        else if (c == '*' || c == '/')
            return 2;
        else if (c == '+' || c == '-')
            return 1;
        else
            return -1;
    }

    static String infix_to_postfix(String exp) {
        String ans = "";
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);

            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')) {
                ans += c;
            } else if (c == '(') {
                s.push(c);
            } else if (c == ')') {
                while (!s.isEmpty() && s.peek() != '(') {
                    ans += s.pop();
                }
                if (!s.isEmpty() && s.peek() == '(') {
                    s.pop();
                }
            } else {
                while (!s.isEmpty() && priority(s.peek()) >= priority(c)) {
                    ans += s.pop();
                }
                s.push(c);
            }
        }

        while (!s.isEmpty()) {
            ans += s.pop();
        }

        return ans;
    }

    public static void main(String[] args) {
        String infixExpression = "a+b*(c^d-e)";
        System.out.println("Postfix: " + infix_to_postfix(infixExpression));
    }
}
