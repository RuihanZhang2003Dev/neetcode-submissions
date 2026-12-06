class Solution {
    public int longestConsecutive(int[] nums) {
        /*
        idea: use a hashmap to store the current longest consecutive sequence, initialize at 1, and 
        if its previous exists, skip, only start to check the sequences when the num itself is the 
        start of the sequence
        */

        Set<Integer> longest = new HashSet<>();

        for (int n: nums) longest.add(n); 
        
        int maxSeq = 0;
        for (int n: longest) {
            if (!longest.contains(n-1)) {
                int len = 1;
                while (longest.contains(n + len)) {
                    len++;
                }
                maxSeq = Math.max(len, maxSeq);
            } 
        }
        return maxSeq;

    }
}
