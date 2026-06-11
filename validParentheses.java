
import java.util.Stack;

public class validParentheses {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        // convert string to char array
        for (char c : s.toCharArray()) {
            if (c == '(' | c == '[' | c == '{') {
                stack.add(c);
                // adds it in order of so we can track () and [] and identify false flags like (]
                
            } else {
                if (c == '{') {
                    if (stack.peek() != '}') {
                        return false;
                    }
                } else if (c == '(') {
                    if (stack.peek() != ')') {
                        return false;
                    }
                } else if (c == '[') {
                    if (stack.peek() != ']') {
                        return false;
                    }
                }
                // correct then, move on.
                stack.pop();
            }
        } 
        return stack.isEmpty();
    }  
}
