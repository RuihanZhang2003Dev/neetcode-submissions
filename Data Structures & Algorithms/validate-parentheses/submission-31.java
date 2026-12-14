class Solution {
    public boolean isValid(String s) {
        /*
        idea: use a stack to store the open parenthesis, and when there is a closed parenthesis, 
        check if the top has the corresponding open parenthesis, if not, then string not valid
        */
        ArrayDeque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i< s.length(); i++) {
            char cur = s.charAt(i);
            if (cur == '(' || cur == '{' || cur == '[') stack.push(cur);
            else {
                if (!stack.isEmpty() && (((cur == ')' && stack.peek() == '(') || 
                (cur == '}' && stack.peek() == '{') || 
                (cur == ']' && stack.peek() == '[')))) stack.pop();
                else return false;
            }
        }
        return stack.isEmpty();
    }
}
