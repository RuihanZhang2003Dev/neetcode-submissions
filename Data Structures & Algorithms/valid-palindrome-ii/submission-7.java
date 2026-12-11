class Solution {
    public boolean validPalindrome(String s) {
        /*
        idea: use 2 pointers, if the current characters do not match, check if by skipping either left
        or right would do the job
        */
        int len = s.length();
        int left = 0;
        int right = len -1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return isPalin(s, left+1, right) || isPalin(s, left, right-1);
            }
            left++;
            right--;
        }
        return true;

    }

    // private method for palindrome
    private boolean isPalin(String s, int left, int right) {
        int i = left; int j = right;
        while (i< j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
}