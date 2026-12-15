class Solution {
    public int evalRPN(String[] tokens) {
        /*
        idea: use a stack
        */
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        for (String cur: tokens) {
            if (cur.equals("+")) {
                int n1 = stack.pop();
                int n2 = stack.pop();
                stack.push(n2 + n1);
            }
            else if (cur.equals("-")) {
                int n1 = stack.pop();
                int n2 = stack.pop();
                stack.push(n2 - n1);
            }
            else if (cur.equals("*")) {
                int n1 = stack.pop();
                int n2 = stack.pop();
                stack.push(n2 * n1);
            }
            else if (cur.equals("/")) {
                int n1 = stack.pop();
                int n2 = stack.pop();
                stack.push(n2 / n1);
            }
            else stack.push(Integer.parseInt(cur));
        }
        return stack.peek();
    }
}
