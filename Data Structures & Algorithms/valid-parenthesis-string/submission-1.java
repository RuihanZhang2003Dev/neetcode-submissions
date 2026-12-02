class Solution {
    public boolean checkValidString(String s) {
        /*
        idea: keep count of minleft parenthesis and max left parenthesis. when minleft reaches under 0, 
        reset it to 0, since it only means that we need more left parenthesis from *, but when maxleft
        reaches under 0, that means it is impossible to form a valid parenthesis string, since it turns
        all * into left parenthesis, and we still dont have enough
        */
        int minLeft =0;
        int maxLeft =0;

        for (int i= 0; i< s.length(); i++) {
            char curC = s.charAt(i);
            if (curC == '(') {
                minLeft++;
                maxLeft++;
            }
            else if (curC == ')') {
                minLeft--;
                maxLeft--;
            }
            else {
                minLeft--;
                maxLeft++;
            }
            if (maxLeft < 0) return false;
            if (minLeft < 0) minLeft = 0;
        }
        return minLeft == 0;
    }
}
