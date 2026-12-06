class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // since we have -1000 to 1000 as nums[i] then we can just create a hashmap for frequency and 
        // an array for bucket sort, where the frequency is the index instead

        Map<Integer, Integer> freq = new HashMap<>();

        for (int n : nums) freq.put(n, freq.getOrDefault(n, 0) +1);
        
        List<Integer>[] numbers = new ArrayList[nums.length+1];

        for (int i= 0; i< numbers.length; i++) {
            numbers[i] = new ArrayList<>();
        } 

        for (int key: freq.keySet()) {
            numbers[freq.get(key)].add(key);
        }

        int[] res = new int[k];
        int index = 0;

        for (int i = numbers.length-1; i >= 0; i--) {
            for (int n : numbers[i]) {
                res[index] = n;
                index++;
                if (index == k) return res;
            }
        }
        return new int[]{};
    }
}
