class Solution {
    Integer[][] tab;

    public String stoneGameIII(int[] stoneValue) {
        tab = new Integer[stoneValue.length][2];

        int total = helper(stoneValue, 0, true);
        if(total == 0) return "Tie";
        return total < 0 ? "Bob" : "Alice";
    }

    public int helper(int[] stones, int i, boolean isAlice){
        if(i >= stones.length) return 0;
        if(tab[i][isAlice ? 0 : 1] != null) return tab[i][isAlice ? 0 : 1];

        int res = 0;
        // alice's turn
        if(isAlice){
            int aliceProfit = Integer.MIN_VALUE;
            int acc = 0;
            for(int t = 0; t < 3; t++){
                if(i+t >= stones.length) break;
                acc+=stones[t+i];
                int tmp = acc + helper(stones, i+t+1, false);
                aliceProfit = Math.max(aliceProfit, tmp);
            }
            res = aliceProfit;
        } else {
            // bob's turn, need to minimize alice's profit
            int aliceProfit = Integer.MAX_VALUE;
            int acc = 0;
            for(int t = 0; t < 3; t++){
                if(i+t >= stones.length) break;
                acc-=stones[t+i];
                int tmp = acc + helper(stones, i+t+1, true);
                aliceProfit = Math.min(aliceProfit, tmp);
            }
            res = aliceProfit;
        }

        tab[i][isAlice ? 0 : 1] = res;

        return res;
    
    }
}