/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    public int guessNumber(int n) {
        return helper(1, n);
    }
    private int helper(int start, int end) {
        int mid = start + ((end - start)/2);
        int res = guess(mid);
        
        
        if (res == 1) return helper(mid + 1, end);
        else if (res == -1)return helper(start, mid -1);
        else return mid;
    }
}