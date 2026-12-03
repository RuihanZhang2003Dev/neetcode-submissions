class Solution {
    public String longestCommonPrefix(String[] strs) {
        // idea: use the first word, and compare all words with t
        String cur = strs[0];
        int count= -1;
        for (String str: strs){
            int tmpCount = 0;
            for (int i = 0; i< Math.min(str.length(), cur.length()); i++) {
                if (str.charAt(i) != cur.charAt(i)) break;
                tmpCount++;
            }
            if (count == -1) count = tmpCount;
            else if (count > tmpCount) count = tmpCount;
        }
        return count == 0 ? "" : cur.substring(0, count);
    }
}