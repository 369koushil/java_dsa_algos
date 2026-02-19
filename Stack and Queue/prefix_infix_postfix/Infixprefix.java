import java.util.Stack;

public class Infixprefix {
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

    static String infix_prefix(String exp){
        Stack<Character>s=new Stack<>();
        StringBuilder string=new StringBuilder(exp);
        string.reverse();
        exp = string.toString();
        StringBuilder ans=new StringBuilder();
        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);

            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')) {
               ans.append(c);
            } else if (c == ')') {
                s.push(c);
            } else if (c == '(') {
                while (!s.isEmpty() && s.peek() != ')') {
                    ans.append(s.pop());
                }
                if (!s.isEmpty() && s.peek() == ')') {
                    s.pop();
                }
            } else {
                while (!s.isEmpty() && priority(s.peek()) > priority(c)) {
                    ans.append(s.pop());                }
                s.push(c);
            }
        }

        while (!s.isEmpty()) {
           ans.append(s.pop());
        }
        return ans.reverse().toString();
    }

    public static void main(String[] args) {
        String infixExpression = "(a+b)*c-d+f";
        System.out.println("Postfix: " + infix_prefix(infixExpression));
    }
}
