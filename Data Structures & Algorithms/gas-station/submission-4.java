class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int sumGas = gas[0];
        int sumCost = cost[0];
        // Global Invariant: Must have total gas >= total cost to complete a loop
        for (int i = 1; i < gas.length; i++) {
            sumGas += gas[i];
            sumCost += cost[i];
        }
        if (sumGas < sumCost) {
            return -1;
        }

        int total = 0;
        int start = 0;
        for (int i = 0; i < gas.length; i++) {
            total += gas[i] - cost[i];
            if (total < 0) {
                start = i + 1;
                total = 0;
                continue;
            }
        }

        return start;
    }
}
