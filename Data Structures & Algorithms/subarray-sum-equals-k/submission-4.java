class Solution {
    public int subarraySum(int[] nums, int k) {
        /*
        idea: use prefix sum and a cursum, check if there is ways to reach cursum -k, if there is, 
        increase the number of ways for result
        */
        Map<Integer, Integer> prefixSum = new HashMap<>();
        prefixSum.put(0, 1);
        int res= 0;
        int curSum = 0;
        for (int n: nums) {
            curSum += n;
            res += prefixSum.getOrDefault(curSum -k, 0);
            prefixSum.put(curSum, prefixSum.getOrDefault(curSum, 0) +1);
        }
        return res;
    }
}