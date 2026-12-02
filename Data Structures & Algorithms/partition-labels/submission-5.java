class Solution {
    public List<Integer> partitionLabels(String s) {
        /*
        idea: record the last recurrence of each letter using a hashmap, then we iterate through the 
        string and partition the string 
        */
        Map<Character, Integer> lastOccur = new HashMap<>();
        int len = s.length();

        for (int i = 0; i < len; i++) lastOccur.put(s.charAt(i), i);
        
        // iterate the string again
        int left = 0;
        List<Integer> res = new ArrayList<>();
        while (left < len) {
            int right = lastOccur.get(s.charAt(left));
            int count = 0;
            while (left <= right) {
                int occur = lastOccur.get(s.charAt(left));
                if (occur > right) right = occur;
                count++;
                left++;
            }
            res.add(count);
        }
        return res;
    }
}
