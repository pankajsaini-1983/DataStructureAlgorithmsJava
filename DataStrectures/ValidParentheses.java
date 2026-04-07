import java.util.Stack;

public class ValidParentheses {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        
        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);
            
            // If it's an opening bracket, push to stack
            if (currentChar == '(' || currentChar == '[' || currentChar == '{') {
                stack.push(currentChar);
            }
            // If it's a closing bracket
            else {
                // If stack is empty, there's no matching opening bracket
                if (stack.isEmpty()) {
                    return false;
                }
                
                char top = stack.pop();
                
                // Check if the popped bracket matches the current closing bracket
                if (currentChar == ')' && top != '(') {
                    return false;
                }
                if (currentChar == ']' && top != '[') {
                    return false;
                }
                if (currentChar == '}' && top != '{') {
                    return false;
                }
            }
        }
        
        // If stack is empty, all brackets were properly matched
        // If stack is not empty, some opening brackets weren't closed
        return stack.isEmpty();
    }
    
    // Alternative approach using HashMap for cleaner matching logic
    public boolean isValidWithMap(String s) {
        Stack<Character> stack = new Stack<>();
        java.util.Map<Character, Character> matchingBrackets = new java.util.HashMap<>();
        matchingBrackets.put(')', '(');
        matchingBrackets.put(']', '[');
        matchingBrackets.put('}', '{');
        
        for (char c : s.toCharArray()) {
            // If it's a closing bracket
            if (matchingBrackets.containsKey(c)) {
                // Get the top element or a dummy value if stack is empty
                char topElement = stack.isEmpty() ? '#' : stack.pop();
                
                // Check if the popped element matches the expected opening bracket
                if (topElement != matchingBrackets.get(c)) {
                    return false;
                }
            }
            // If it's an opening bracket
            else {
                stack.push(c);
            }
        }
        
        return stack.isEmpty();
    }
    
    // Example usage
    public static void main(String[] args) {
        ValidParentheses solution = new ValidParentheses();
        
        String[] testCases = {
            "()",        // true
            "()[]{}",    // true
            "(]",        // false
            "([)]",      // false
            "{[]}",      // true
            "(",         // false (unclosed)
            ")",         // false (never opened)
            "([{}])",    // true
            "{[()()]}",  // true
        };
        
        for (String test : testCases) {
            boolean result = solution.isValid(test);
            System.out.println("\"" + test + "\" is " + (result ? "VALID" : "INVALID"));
        }
        
        // Trace through an example
        System.out.println("\nTracing \"([{}])\":");
        String traceString = "([{}])";
        Stack<Character> traceStack = new Stack<>();
        
        for (int i = 0; i < traceString.length(); i++) {
            char c = traceString.charAt(i);
            System.out.print("Processing '" + c + "': ");
            
            if (c == '(' || c == '[' || c == '{') {
                traceStack.push(c);
                System.out.println("Pushed to stack. Stack: " + traceStack);
            } else {
                char top = traceStack.pop();
                System.out.print("Popped '" + top + "' from stack. ");
                
                boolean matches = false;
                if (c == ')' && top == '(') matches = true;
                if (c == ']' && top == '[') matches = true;
                if (c == '}' && top == '{') matches = true;
                
                System.out.println("Matches? " + matches + ". Stack: " + traceStack);
            }
        }
        
        System.out.println("Final stack empty? " + traceStack.isEmpty());
    }
}
