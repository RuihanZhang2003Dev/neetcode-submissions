class Solution {
    public int calPoints(String[] operations) {
        /*
        idea: use a stack, since all operations are valid, no need to check edge cases
        */
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int sum = 0;

        for (String op: operations) {
            if (op.equals("+")) {
                int n1 = stack.pop();
                int n2 = stack.peek();
                stack.push(n1);
                stack.push(n1 + n2);
                sum += stack.peek();
            }
            else if (op.equals("D")) {
                stack.push(stack.peek() * 2);
                sum += stack.peek();
            }
            else if (op.equals("C")) sum -= stack.pop(); 
            else {
                int n = Integer.parseInt(op);
                stack.push(n);
                sum += n;
            }
        }
        return sum;
    }
}