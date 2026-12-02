class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        /*
        idea: since we only take the larger part when we compare triplets, if in the triplet there is
        1 number larger than the target, that means we can never undo it if we use that triplet to 
        reach the target, hence we skip the current triplet. if all 3 elements in the current triplets
        is <= target, then we can use it. and if we can find all 3 elements from the valid triplets, 
        then we can form target
        */

        boolean avail1 = false;
        boolean avail2 = false;
        boolean avail3 = false;

        int t0 = target[0];
        int t1 = target[1];
        int t2 = target[2];


        for (int[] triplet: triplets) {
            int e1 = triplet[0];
            int e2 = triplet[1];
            int e3 = triplet[2];

            if (e1 > t0  || e2 > t1 || e3 > t2) continue;
            
            avail1 = avail1 || e1 == t0;
            avail2 = avail2 || e2 == t1;
            avail3 = avail3 || e3 == t2;
        }

        return avail1 && avail2 && avail3;
    }
}
