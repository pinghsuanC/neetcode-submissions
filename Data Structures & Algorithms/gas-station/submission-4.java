class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        /*
        Intuition:
        tbh the greedy confuses me the most cause' most of them need math proofs to be sure...

        -> it's important "It's guaranteed that at most one solution exists." stated
            If there is a surplus, then there must be a solution somewhere.
            -> total gas >= cost = there is a surplus of total gas at least
                sumGas(0, n) > sumCost(0, n)
        -> try all the starting points i from 0 to n
            if total gas starting from i, sumDiff(i, ... i + k) < 0
            it means that this starting point is invalid
                Anything in between can't be a starting point, cause' we continued until k to fail:
                    sumGas(i, k-1) - sumCost(i, k-1) >= 0
                    if there is a point a (i >= a >= k) that's valid, it means
                    sumGas(a, k) - sumCost(a, k) >= 0
                    Then sumGas(i, a) - sumCost(i, a) < 0
                    It contradicts the conclusion that the route fails at k, it should have failed at a already
        */


        int sumGas = 0, sumCost = 0, n = gas.length;
        for(int i = 0; i < n; i++){
            sumGas+=gas[i];
            sumCost+=cost[i];
        }
        if(sumGas < sumCost) return -1;

        int total = 0, start = 0;
        for(int i = 0; i < n; i++){
            total += gas[i] - cost[i];
            if(total < 0){
                start = i+1;
                total = 0;
            }
        }

        return start;
    }
}






