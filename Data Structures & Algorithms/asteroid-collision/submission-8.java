class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        /*
        idea: use a stack to store all the asteroids, mind the directions
        */

        ArrayDeque<Integer> remain = new ArrayDeque<>();
        
        for (int cur: asteroids) {
            if (cur > 0) {
                remain.push(cur);
            }
            else {
                int absWeight = Math.abs(cur);
                while (!remain.isEmpty() && 
                remain.peek() > 0 && 
                absWeight > remain.peek()) remain.pop();

                if (remain.isEmpty() || remain.peek() < 0) remain.push(cur);
                else if (absWeight == remain.peek()) remain.pop();
            }
        }
        int[] res = new int[remain.size()];
        for (int i = res.length -1; i >= 0; i--) res[i] = remain.pop();
        
        return res;
    }
}