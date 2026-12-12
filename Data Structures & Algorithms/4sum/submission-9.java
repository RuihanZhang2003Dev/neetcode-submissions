class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        /*
        idea: this is identical to 3 sum, but just with an extra pointer
        */
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        int len= nums.length;
        long t = (long) target;
        for (int i = 0; i< len; i++) {
            if (i > 0 && nums[i] == nums[i-1]) continue;
            long n1= nums[i];
            for (int j = i+1; j < len; j++) {
                if (j > i+1 && nums[j] == nums[j-1]) continue;
                long n2 = nums[j];
                int left = j+1;
                int right = len-1;
                while (left < right) {
                    long l= nums[left];
                    long r = nums[right];
                    long sum =  n1 + n2 + l + r;
                    if (sum == t) {
                        res.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        left++;
                        right--;
                        while (left < right && nums[left] == nums[left-1]) left++;
                    }
                    else if (sum < t) left++;
                    else right--;
                }
            }
        }
        return res;
    }
}