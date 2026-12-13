class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        /*
        idea: iterate through the array, record the latest occurrance of current nums, if there is
        a previous occurrence, then calculate if it is < k
        */
        
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i< nums.length; i++) {
            int cur = nums[i];
            if (map.containsKey(cur) && i - map.get(cur) <= k) return true;
            map.put(cur, i);
        }
        return false;
    }
}