class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int start = 0, total=0, remain = 0;

        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];

            if (remain >= 0)
                remain += diff;
            else {
                remain = diff;
                start = i;
            }
            total += diff;
        }
        if (total < 0)
            return -1;
        else
            return start;
    }

}