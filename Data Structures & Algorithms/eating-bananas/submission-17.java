class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        /*
        idea: find the max pile and set the max speed there, go until min speed is > max speed. test 
        each speed to see if we can eat all piles within time with the current speed and make adjustment
        off it
        */

        long minSpeed = 1;
        long maxSpeed = 1;
        
        for (int pile: piles) maxSpeed = Math.max((long) pile, maxSpeed);
        long best = maxSpeed;

        while (minSpeed <= maxSpeed) {
            long midSpeed = minSpeed + ((maxSpeed - minSpeed) /2);
            long timeTaken = 0;

            for (int pile: piles) {
                if (pile % midSpeed > 0) timeTaken++;
                timeTaken += pile / midSpeed;
            }

            // ate too slow, increase speed
            if (timeTaken > h) minSpeed = midSpeed+1;
            // ate fast enough, check if we got better options 
            else {
                best = Math.min(midSpeed, best);
                maxSpeed = midSpeed -1;
            }
        }
        return (int) best;
    }
}
