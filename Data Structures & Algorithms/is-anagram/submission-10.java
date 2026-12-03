class Solution {
    public boolean isAnagram(String s, String t) {
        // idea: use frequency list
        int lens = s.length();
        int lent = t.length();

        if (lens != lent) return false;
        int[] freq = new int[26];
        for (int i = 0; i< lens; i++){ 
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }
        for (int f: freq) {
            if (f != 0) return false;
        }
        return true;
    }
}
