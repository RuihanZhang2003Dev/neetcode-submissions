class Solution {
    public int lengthOfLongestSubstring(String s) {
        /*
        idea: use a dynamic window, expand when there is no repeated char and when there is, shrink 
        until there is not
        */
        int len = s.length();
        if (len <= 1) return len;
        int left =0;
        int right = 0;
        int longest = 0;
        Set<Character> has = new HashSet<>();
        
        while (right < len) {
            char cur = s.charAt(right);
            if (!has.contains(cur)) {
                has.add(cur);
                longest = Math.max(right - left + 1, longest);
                right++;
            }
            else {
                while (left < right && s.charAt(left) != cur) {
                    has.remove(s.charAt(left));
                    left++;
                }
                left++; // 1 last shrinking since we only shrunk until char at left is equal to char
                // at right
                right++;
            } 
        }
        return longest;
    }
}
