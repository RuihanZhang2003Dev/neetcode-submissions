class Solution {
    public int shipWithinDays(int[] weights, int days) {
        /*
        idea: koko that can eat multiple piles a day, set the min speed to maximum weight on the belt
        since the belt has to be able to transport all cargos
        */
        int maxSpeed = 0;
        int minSpeed = 0;

        for (int w: weights) {
            minSpeed = Math.max(minSpeed, w);
            maxSpeed += w;
        }

        int best = maxSpeed;
        while (minSpeed <= maxSpeed) {
            int midSpeed = minSpeed + ((maxSpeed - minSpeed)/2);

            int count = 1;
            int capacity = midSpeed;
            for (int w: weights) {
                if (capacity < w) {
                    count++;
                    capacity = midSpeed;
                }
                capacity -= w;
            }

            // need too many days to ship cargo, hence need more speed
            if (count > days) minSpeed = midSpeed +1;
            // fast enough, look for slower options to find better answer
            else {
                best = Math.min(midSpeed, best);
                maxSpeed = midSpeed -1;
            }
        } 
        return best;
    }
}