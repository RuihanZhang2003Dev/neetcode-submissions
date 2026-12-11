class Solution {
    public String mergeAlternately(String word1, String word2) {
        /*
        idea: use a stringbuilder
        */
        StringBuilder res = new StringBuilder();
        int ind = 0;
        while (ind < word1.length() && ind < word2.length()) {
            res.append(word1.charAt(ind));
            res.append(word2.charAt(ind));
            ind++;
        }
        while (ind < word1.length()) {
            res.append(word1.charAt(ind));
            ind++;
        }
        while (ind < word2.length()) {
            res.append(word2.charAt(ind));
            ind++;
        }
        return new String(res);
    }
}