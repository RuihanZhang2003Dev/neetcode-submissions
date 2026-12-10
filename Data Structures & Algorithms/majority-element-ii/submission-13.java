class Solution {
    public List<Integer> majorityElement(int[] nums) {
        /*
        idea: use boyers moore, keep count of 2 candidates, if current number is neither of them 
        decrease count of both of them, if the current number is one of them, increase its count
        if the count goes under 0, change candidate
        */

        int can1 = Integer.MIN_VALUE; int can2 = Integer.MIN_VALUE;
        int count1 = 0; int count2 = 0;

        for (int n: nums) {
            if (can1 == Integer.MIN_VALUE) can1 = n;
            else if (can1 != n && can2 == Integer.MIN_VALUE) can2 = n;
            else if (count1 == 0 && can1 != n && can2 != n) can1 = n;
            else if (count2 == 0 && can1 != n && can2 != n) can2 = n;
            

            if (can1 != n && can2 != n) {
                count1--;
                count2--;
            }

            if (can1 == n) count1++;
            if (can2 == n) count2++;
            
        }
        
        count1= 0; count2= 0;
        for (int n: nums) {
            if (can1 == n) count1++;
            if (can2 == n) count2++;
        }
        List<Integer> res = new ArrayList<>();
        if (count1 > nums.length/3) res.add(can1);
        if (count2 > nums.length/3) res.add(can2);
        return res;
    }
}