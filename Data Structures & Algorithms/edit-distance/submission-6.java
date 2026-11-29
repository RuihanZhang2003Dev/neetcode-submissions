class Solution {
    public int minDistance(String word1, String word2) {
        /*
        idea: iterate through word1 and word2, if current char is equal, advance in both words, if
        not, then we have 3 choices: 1. insert, that means we advance in word 2. 2. delete, that means 
        we advance in word 1. 3. replace, that means we advance in both words. we will take the minimum
        steps needed out of the 3
        */
        int len1 = word1.length();
        int len2 = word2.length();

        int[][] ways = new int[len1+1][len2+1];

        // base cases: if after iterating through one of the word and we still cannot get to the second
        // word, we have to either add/delete the remaining word which takes the same amount of steps
        for (int i = 0; i < len1 +1; i++) {
            ways[i][len2] = len1 -i;
        }

        for (int i = 0; i < len2 +1; i++) {
            ways[len1][i] = len2 -i;
        }

        for (int i = len1 -1; i >= 0; i--) {
            for (int j = len2 -1; j>= 0; j--) {
                char c1= word1.charAt(i);
                char c2 = word2.charAt(j);
                // equal, advance both words
                if (c1 == c2) {
                    ways[i][j] = ways[i+1][j+1];
                }
                else {
                    int insert = ways[i][j+1];
                    int delete = ways[i+1][j];
                    int replace = ways[i+1][j+1];

                    ways[i][j] = 1+ Math.min(Math.min(delete, replace), insert);
                }
            }
        }
        return ways[0][0];
    }
}
