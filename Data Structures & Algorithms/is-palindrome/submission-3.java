class Solution {
    public boolean isPalindrome(String s) {
        /*
        idea: use 2 pointers and ascii comparison
        */
        int left = 0;
        int right = s.length()-1;
        
        while (left <= right) {
            char l= Character.toLowerCase(s.charAt(left));
            char r = Character.toLowerCase(s.charAt(right));
            if (isAlphaNum(l) && isAlphaNum(r)) {
                if (l != r) return false;
                left++;
                right--;
            }
            else {
                if (!isAlphaNum(l)) left++;
                if (!isAlphaNum(r)) right--;
            }
        }
        return true;
    }

    // private method to check if a character is alphanumeric
    private boolean isAlphaNum(char c) {
        return (c - '0' <= 9 && c - '0' >= 0) || (c - 'a' <= 26 && c -'a' >= 0);
    }
}
