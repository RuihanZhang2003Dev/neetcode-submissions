class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        /*
        idea: if there is not enough gas for all station, then impossible. if there is enough gas, then
        we find the right gas station to start with. the right gas station will have enough gas to go
        to the next station. if at some point there is no more gas left, then that is not a valid start
        reset and find the next valid start, we are garanteed to find a result
        */

        int totalGasLeft = 0;
        int curGasLeft = 0;
        int valid = 0;
        for (int i = 0; i< gas.length; i++) {
            totalGasLeft += gas[i] - cost[i];
            curGasLeft += gas[i] - cost[i];

            if (curGasLeft < 0) {
                curGasLeft = 0;
                valid = i+1;
            }
        }
        if (totalGasLeft < 0) return -1;
        return valid;
    }
}
