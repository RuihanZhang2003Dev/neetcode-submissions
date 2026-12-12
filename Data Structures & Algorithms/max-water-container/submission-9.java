class Solution {
    public int maxArea(int[] heights) {
        /*
        idea: have 2 pointers, left and right, shrink the shorter side as the longer side has more 
        potential to reach larger area, keep track of max area
        */
        int maxArea = 0;
        int left = 0;
        int right = heights.length-1;
        while (left < right) {
            int l = heights[left];
            int r = heights[right];
            int cur = Math.min(l, r) * (right - left);
            maxArea = Math.max(maxArea, cur);
            if (l > r) right--;
            else left++;
        }
        return maxArea;
    }
}
