class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        /*
        idea: use a hashmap to store the position and the speed, then sort the position, use a stack
        to store the car fleet, if the current one is faster than the top of the stack, merge them 
        together, otherwise push it as an independant fleet
        */

        Map<Integer, Integer> cars = new HashMap<>();

        for (int i = 0; i< position.length; i++) {
            cars.put(position[i], speed[i]);
        }

        Deque<Double> times = new ArrayDeque<>();
        Arrays.sort(position);
        for (int i = position.length -1; i >= 0; i--) {
            double curTime = (double) (target - position[i]) / cars.get(position[i]);

            if (times.isEmpty()) times.push(curTime);
            else if (curTime > times.peek()) times.push(curTime);
            
        }
        return times.size();
    }
}
