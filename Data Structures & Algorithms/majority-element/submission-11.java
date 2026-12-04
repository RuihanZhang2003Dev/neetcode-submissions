class Solution {
    public int majorityElement(int[] nums) {
        /*
        idea: iterate throught the array, store the current majority element, increase the count if we
        encounter more of it and if we encounter smt else we decrease the count
        */
        int res =0;
        int count =0;
        for (int num: nums) {
            if (count == 0) res = num;
            if (num == res) count++;
            else count--;
        }

        return res;
    }
}