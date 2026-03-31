import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Scanner;

    public class BalancedParentheses {
        public static boolean checkBalancedParentheses(String str) {
            Deque<Character> stack = new ArrayDeque<>();

            for (char ch : str.toCharArray()) {

                if (ch == '(' || ch == '[' || ch == '{') {
                    stack.push(ch);
                }
                else if (ch == ')' || ch == ']' || ch == '}') {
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
                    (open == '[' && close == ']') ||
                    (open == '{' && close == '}');
        }
    }

