class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        /*
        idea: go from back to front to garantee that the numbers we overwrite will be already iterated
        through
        */
        int ind1 = m -1;
        int ind2 = n -1;
        for (int i = nums1.length-1; i>= 0; i--) {
            if (ind1 < 0) {
                nums1[i] = nums2[ind2];
                ind2--;
            }
            else if (ind2 <0) {
                nums1[i] = nums1[ind1];
                ind1--;
            }

            else if (nums1[ind1] < nums2[ind2]) {
                nums1[i] = nums2[ind2];
                ind2--;
            }
            else if (nums2[ind2] <= nums1[ind1]){
                nums1[i] = nums1[ind1];
                ind1--;
            }
        }

    }
}