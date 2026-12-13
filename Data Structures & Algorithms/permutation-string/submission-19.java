class Solution {
    public boolean checkInclusion(String s1, String s2) {
        /*
        idea: use fixed sized window, have 1 frequency list, and iterate through s2 to move the window
        */
        int len1 = s1.length();
        int len2 = s2.length();
        if (len1 > len2) return false;
        int left = 0;
        int right = len1-1;
        int[] freq = new int[26];
        int matched= 0;
        // start initial window and get initial matched
        for (int i = 0; i < len1; i++) {    
            freq[s1.charAt(i) - 'a']--;
            freq[s2.charAt(i) - 'a']++;
        }

        for (int n: freq) {
            if (n == 0) matched++;
        }
        while (right < len2) {
            // if the current window matches, return true, otherwise move to next window
            // every time we move it 4 scenarios: by removing left we have now 1+/1- matched, same for
            // adding right
            if (matched == 26) return true;
            else {
                if (right == len2-1) return false;
                if (freq[s2.charAt(left)- 'a'] == 0) matched--;
                else if (freq[s2.charAt(left)- 'a'] == 1) matched++;
                freq[s2.charAt(left)- 'a']--;
                left++;
                right++;
                freq[s2.charAt(right) - 'a']++;
                if (freq[s2.charAt(right) - 'a'] == 0) matched++;
                else if (freq[s2.charAt(right) - 'a'] == 1) matched--;
            }
        }
        return false;
    }
}
