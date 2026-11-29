class Solution {
    public boolean lemonadeChange(int[] bills) {
        /*
        idea: bill value is 5 10 20, so for 5 just take it, for 10 decrease the value of 5 by 1, and we
        do not have to count 20s since we cannot return 20s, so array of length 2 to store the number
        of 10s and 5s
        */

        // 0 for 5s in bill_left
        // 1 for 10s
        int[] bill_left = new int[2];
        for (int bill: bills) {
            if (bill == 5) bill_left[0]++;
            else if (bill ==10) {
                if (bill_left[0] > 0) {
                    bill_left[0]--;
                    bill_left[1]++;
                }
                else return false;
            }
            else if (bill == 20) {
                if (bill_left[1] >0 && bill_left[0] > 0) {
                    bill_left[1]--;
                    bill_left[0]--;
                }
                else if (bill_left[0] > 2) {
                    bill_left[0] -=3;
                }
                else return false;
            }
        }
        return true;
    }
}