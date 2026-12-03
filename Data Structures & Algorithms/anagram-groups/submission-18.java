class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // idea: use a hashmap, key is the sorted version and the value will be list of strings
        List<List<String>> res = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();

        for (String str: strs) {
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String sorted = new String(arr);
            if (!map.containsKey(sorted)) map.put(sorted, new ArrayList<>());
            map.get(sorted).add(str);
        }
        for (String key: map.keySet()) {
            res.add(map.get(key));
        }
        return res;
    }
}
