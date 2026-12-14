class MinStack {
    /*
    idea: have a minstack on the side to store the min in the current stack, when we push a new num in
    the main stack, if the new num < current top of min stack then push num, other wise re push top
    of min stack, when pop, pop both
    */
    ArrayDeque<Integer> main;
    ArrayDeque<Integer> min;

    public MinStack() {
        main = new ArrayDeque<>();
        min = new ArrayDeque<>();    
    }
    
    public void push(int val) {
        main.push(val);
        if (min.isEmpty() || val < min.peek()) min.push(val);
        else min.push(min.peek());
    }
    
    public void pop() {
        main.pop();
        min.pop();
    }
    
    public int top() {
        return main.peek();
    }
    
    public int getMin() {
        return min.peek();
    }
}
