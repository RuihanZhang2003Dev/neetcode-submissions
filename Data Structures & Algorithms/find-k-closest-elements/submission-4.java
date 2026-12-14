class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        /*
        idea: shrink from the whole array, shrink from the number further away from the target x, 
        shrink until the window has size k
        */

        int left = 0;
        int right = arr.length-1;

        while (right - left + 1> k) {
            int leftDiff = Math.abs(arr[left] - x);
            int rightDiff = Math.abs(arr[right] - x);
            if (leftDiff > rightDiff) left++;
            else right--;
        }

        List<Integer> res = new ArrayList<>();
        for (int i = left; i<= right; i++) res.add(arr[i]);
        
        return res;
    }
}