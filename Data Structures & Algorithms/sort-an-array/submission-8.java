class Solution {
    public int[] sortArray(int[] nums) {
        /*
        idea: use quicksort, quicksort would require partition 
        */
        quickSort(nums, 0, nums.length -1);
        return nums;
    }

    // private function for quicksort
    private void quickSort(int[] nums, int start, int end) {
        if (start > end) return;
        int mid = partition(nums, start, end);
        quickSort(nums, start, mid -1);
        quickSort(nums, mid + 1, end);
    }

    // private partition
    private int partition(int[] nums, int s, int e) {
        // what is does is using the start as pivot, s and e as 2 pointers, when s > start and e <
        // start, switch place and at the end, switch pivot with mid cuz that is where it needs to be
        int i = s; int j = e; int pivot = nums[s];

        while (i < j) {
            // i iterate until the end, not j, to ensure that 
            while (i <= j && nums[i] <= pivot) i++;
            while (nums[j] > pivot) j--;

            if (i < j) {
                int tmp = nums[i];
                nums[i] = nums[j];
                nums[j] = tmp;
            }
        }
        // at the end, perform final switch between pivot and mid
        nums[s] = nums[j];
        nums[j] = pivot;
        return j;

    }

}