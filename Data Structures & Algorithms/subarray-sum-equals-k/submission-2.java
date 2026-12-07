class Solution {
    public int subarraySum(int[] nums, int k) {
        /*
        idea: prefix sums, use a hashmap to store the number of ways to reach the current sum, if the
        current sum already exists, then increase the number of ways by 1
        
        */
        Map<Integer, Integer> map = new HashMap<>();
        int res = 0;
        int curSum = 0;

        map.put(0, 1);
        for (int n: nums) {
            curSum += n;
            if (map.containsKey(curSum -k)) res += map.get(curSum -k);
            map.put(curSum, map.getOrDefault(curSum, 0) +1);
        }
        return res;
    }
}