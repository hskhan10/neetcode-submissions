class Solution {
    public boolean isValid(String s) {
        Set<Character> openingChars = Set.of('(', '{', '[');
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            Character curElement = s.charAt(i);

            // If opening bracket
            if (openingChars.contains(curElement)) {
                stack.push(curElement);

            } else { // Closing brackets
                if (stack.empty()) return false; // No valid complement to evaluate

                Character topElement = stack.pop();
                if (curElement == ')' && topElement != '(') return false;
                if (curElement == ']' && topElement != '[') return false;
                if (curElement == '}' && topElement != '{') return false;
            }
        }

        return stack.empty();
    }
}
