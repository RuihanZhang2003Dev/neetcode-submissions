class Solution {
    public int mySqrt(int x) {
        /*
        idea: start with half of x, decrease number by 1 if x too large, increase number by 1 if x too
        small, calculate the difference
        */
        if (x == 1) return 1;
        long res = 0;
        long start = 0;
        long end = x;
        while (start <= end) {
            long mid = start + ((end -start)/2);
            long prod = mid * mid;
            if ((long) x < prod) end = mid -1;
            else if ((long) x > prod) {
                res = mid;
                start = mid +1;
            }
            else return (int) mid;
        } 

        return (int) res;
    }
}