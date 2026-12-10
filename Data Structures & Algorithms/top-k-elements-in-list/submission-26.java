class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        /*
        idea: use hashmap to store frequency, then use bucket sort to group the numbers with same freq
        by using the frequency as index
        */
        Map<Integer, Integer> freq = new HashMap<>();
        int len = nums.length;

        for (int n: nums) freq.put(n, freq.getOrDefault(n, 0) +1);

        List<Integer>[] lists = new ArrayList[len+1];
        for (int i = 0; i<= len; i++) lists[i] = new ArrayList<>();
        for (int key: freq.keySet()) lists[freq.get(key)].add(key);

        int[] res = new int[k];
        int count = 0;
        for (int i = len; i>= 0; i--) {
            if (!lists[i].isEmpty()) {
                for (int n: lists[i]) {
                    res[count] = n;
                    count++;
                    if (count == k) return res;
                }
            }
        }
        return new int[]{};
    }
}
