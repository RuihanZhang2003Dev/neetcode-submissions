class Solution {
    public int[] twoSum(int[] nums, int target) {
        // idea: use a hashmap and use the remain of target - cur num as key and index as value
        Map<Integer, Integer> remain= new HashMap<>();
        for (int i = 0; i< nums.length; i++) {
            int cur = nums[i];
            if (remain.containsKey(target -cur)) return new int[]{remain.get(target -cur), i};
            remain.put(cur, i);
        }
        return new int[]{};
    }
}
