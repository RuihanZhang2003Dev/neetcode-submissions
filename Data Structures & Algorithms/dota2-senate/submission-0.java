class Solution {
    public String predictPartyVictory(String senate) {
        /*
        idea: keep a count of which one's right prevails, increment when it is radiant and decrement
        when it is dire. iterate through the senate and use a stringbuilder to append their next round 
        when the right is exercised
        */

        StringBuilder sb = new StringBuilder(senate);
        int count = 0;
        int ind = 0;

        while (ind < sb.length()) {
            char c = sb.charAt(ind);
            if (c == 'R') {
                // if there is more dire exercising right, then append dire's next round when encounter 
                // radiant as it exercises its right
                if (count < 0) sb.append('D');
                count++;
            }
            else {
                if (count > 0) sb.append('R');
                count--;
            }
            ind++;
        }
        return count > 0 ? "Radiant" : "Dire";
    }
}