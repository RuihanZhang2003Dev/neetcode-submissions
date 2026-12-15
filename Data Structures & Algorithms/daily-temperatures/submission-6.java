class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        /*
        idea: use a stack of int[] to store the days + the temp, iterate through the stack and when 
        the current temp is higher than the top of the stack, pop the top of the stack
        */
        int len = temperatures.length;
        ArrayDeque<int[]> stack = new ArrayDeque<>();
        int[] res = new int[len];
        for (int i = 0; i< len; i++) {
            int curTemp = temperatures[i];
            while (!stack.isEmpty() && curTemp > stack.peek()[1]) {
                int past = stack.pop()[0];
                res[past] = i - past;
            }
            stack.push(new int[]{i, curTemp});
        }
        return res;
    }
}
