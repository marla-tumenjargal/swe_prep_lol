public class addTwoNumbers {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

    }
}

/*
2 - 4 - 3
5 - 6 - 4

243 + 564 = 807
output is 708

steps:
(1) convert linked lists to two integers
(2) add two integers
(3) return integer reversed (recursion)
*/


/*
Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(' | c == '{' | c == '[') {
                // we must have the opposite one so
                stack.push(c);
            } else {
                if (c == ')') {
                    if (stack.peek() != '(') {
                        return false;
                    }
                } else if (c == '}') {
                    if (stack.peek() != '{') {
                        return false;
                    }
                } else if (c == ']') {
                    if (stack.peek() != '[') {
                        return false;
                    }
                }

            stack.pop(); // why are we popping the stack here?
            }
        }
        return stack.isEmpty();
         */