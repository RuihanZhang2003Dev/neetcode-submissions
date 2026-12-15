class StockSpanner {
    /*
    idea: use 1 stack to store the span, when we encounter a larger number than the top element in the
    stack (meaning the current price is larger than the past) we will pop the current and add 1 to the 
    sequence

    issue: if we have 100, 1, 101, then if we only look at the top of the stack, then it yields 2 for 
    101 when it should yield 3
    */
    Deque<int[]> stack; 
    public StockSpanner() {
        stack = new ArrayDeque<>();
    }
    
    public int next(int price) {
        int count = 1;
        if (stack.isEmpty()) {
            stack.push(new int[]{price, count});
        }
        else {
            while (!stack.isEmpty() && price >= stack.peek()[0]) count += stack.pop()[1];
            stack.push(new int[]{price, count});
        }
        return count;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */