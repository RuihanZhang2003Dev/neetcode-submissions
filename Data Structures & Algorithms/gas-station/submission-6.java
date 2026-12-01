class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        /*
        idea: if there is not enough gas for all station, then impossible. if there is enough gas, then
        we find the right gas station to start with. the right gas station will have enough gas to go
        to the next station. if at some point there is no more gas left, then that is not a valid start
        reset and find the next valid start, we are garanteed to find a result
        */

        int totalGas = 0;
        int totalCost = 0;

        int gasLeft = 0;
        int valid = -1;
        for (int i = 0; i< gas.length; i++) {
            int curGas = gas[i];
            int curCost = cost[i];
            totalGas += curGas;
            totalCost += curCost;

            gasLeft += curGas - curCost;
            if (gasLeft < 0) {
                gasLeft = 0;
                valid = -1;
            }
            else if (gasLeft >= 0 && valid == -1) valid = i;
        }
        if (totalGas < totalCost) return -1;
        return valid;
    }
}
