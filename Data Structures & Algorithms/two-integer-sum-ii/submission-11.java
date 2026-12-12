class Solution {
    public int[] twoSum(int[] numbers, int target) {
        /*
        idea: so non decreasing order, use 2 pointers and start with 2 sides, shrink sides depending
        on the current sum, if the current sum < target, then move left and if > move right
        */

        int len = numbers.length;
        int sum = 0;
        int left = 0;
        int right = len -1;

        while (left < right) {
            sum = numbers[left] + numbers[right];
            if (sum == target) return new int[]{left+1, right +1};
            else {
                if (sum < target) left++;
                else if (sum > target) right--;
            }
        }
        return new int[]{};
    }
}
