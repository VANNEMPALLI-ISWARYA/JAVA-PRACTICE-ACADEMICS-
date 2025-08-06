package stack;

import java.util.Stack;

public class BracketValidator {
    public static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
             if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (!isMatchingPair(top, ch)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    private static boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')') ||
                (open == '{' && close == '}') ||
                (open == '[' && close == ']');
    }

    public static void main(String[] args) {
        String test1 = "({[]})";
        String test2 = "([)]";
        String test3 = "((())";

        System.out.println(test1+"is balanced"+isBalanced(test1));
        System.out.println(test2+"is balanced"+isBalanced(test2));
        System.out.println(test3+"is balanced"+isBalanced(test3));
    }
}
