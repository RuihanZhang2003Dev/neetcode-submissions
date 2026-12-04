class Solution {
    public int[] sortArray(int[] nums) {
        // idea: quicksort
        quickSort(nums, 0, nums.length-1);
        return nums;
    }

    private void quickSort(int[] nums, int start, int end){
        if (start > end) return ;
        int mid = partition(nums, start, end);
        quickSort(nums, start, mid -1);
        quickSort(nums, mid+1, end);
    }

    private int partition(int[] nums, int start, int end) {
        int i = start; int j = end;
        int pivot = nums[start];

        while (i <= end && i< j) {
            while (i <= end && nums[i] <= pivot) i++;
            while (nums[j] > pivot) j--;

            // when i > pivot and j < pivot, switch their places
            if (i < j) {
                int tmp = nums[i];
                nums[i] = nums[j];
                nums[j] = tmp;
            }
        }
        nums[start] = nums[j];
        nums[j] = pivot;

        return j;
            
    }
}