class Solution {
    public int characterReplacement(String s, int k) {
        /*
        idea: use a hashmap to record the frequency of the characters in the current window, if the
        size of the window - the most frequent char > k that means we cannot have k replacement and
        still have a uniform string, in this case, we shrink
        at each step, update the frequency and check if it is the max window
        */
        int len = s.length();
        int left = 0;
        int right = 0;
        int maxFreq = 0;
        int maxWind = 0;
        int[] freq = new int[26];

        while (right < len) {
            char cur = s.charAt(right);
            freq[cur - 'A']++;
            maxFreq = Math.max(maxFreq, freq[cur- 'A']);
            int curWind = right - left +1;
            while (curWind - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
                curWind--;
            }
            maxWind = Math.max(curWind, maxWind);
            right++;
        }
        return maxWind;
    }
}
