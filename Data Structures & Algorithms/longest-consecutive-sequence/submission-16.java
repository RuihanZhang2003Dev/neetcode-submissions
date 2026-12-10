class Solution {
    public int longestConsecutive(int[] nums) {
        /*
        idea: use a hashset to store the numbers in the array, then we check if the current number has
        its -1 in the set, if so then we do nothing, if not then we check its longest sequence by 
        increasing (no longer needs to check for decreasing since we start at a number without prev)
        */
        Set<Integer> ns = new HashSet<>();
        for (int n: nums) {
            if (!ns.contains(n)) ns.add(n);
        }
        int maxSeq= 0;
        for (int n: ns) {
            if (!ns.contains(n-1)) {
                int cur = n;
                int curSeq =0;
                while (ns.contains(cur)) {
                    cur++;
                    curSeq++;
                }
                maxSeq = Math.max(curSeq, maxSeq);
            }
        }
        return maxSeq;

    }
}
