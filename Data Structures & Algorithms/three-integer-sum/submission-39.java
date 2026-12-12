class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        /*
        idea: 3 sum is 2 sum with an extra pointer, fix the current number and use 2 pointer to find
        possible combination that reaches 0.
        */
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();  
        int len = nums.length;
        for (int i = 0; i< len; i++) {
            if (i > 0 && nums[i] == nums[i-1]) continue;
            int left = i +1;
            int right = len -1;
            int cur = nums[i];

            while (left < right) {
                int l = nums[left];
                int r = nums[right];
                int sum = cur + l + r;
                if (sum == 0) {
                    List<Integer> tmp = Arrays.asList(cur, l ,r);
                    if (!res.contains(tmp)) res.add(tmp);
                    left++;
                    right--;
                    while (left < right && nums[left]== nums[left-1]) left++;
                }
                else if (sum < 0) left++;
                else right--;
            }   
        }
        return res;
    }
}
