class Solution {
    public List<Integer> majorityElement(int[] nums) {
        /*
        idea: boyers moore voting system, to get the majority element
        */
        int len = nums.length;
        List<Integer> res = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        int can1 = Integer.MIN_VALUE;
        int can2 = Integer.MIN_VALUE;
        int count1 = 0;
        int count2 = 0;
        for (int n: nums) {
            map.put(n, map.getOrDefault(n, 0) +1);
            if (can1 == Integer.MIN_VALUE) can1 = n;
            else if (can2 == Integer.MIN_VALUE && can1 != n) can2 = n;
            else if (count1 == 0 && can1 != n && can2 != n) can1 = n;
            else if (count2 == 0 && can1 != n && can2 != n) can2 = n;

            if (n != can1 && n != can2) {
                count1--;
                count2--;
            }

            if (can1 == n) count1++;
            if (can2 == n) count2++;
            
        }
        // after getting the survived numbers, get their frequency
        if (map.getOrDefault(can1, 0) > len/3) res.add(can1);
        if (map.getOrDefault(can2, 0) > len/3) res.add(can2);
        return res;
    }
}