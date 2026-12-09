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

        int res = isAlice ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        // alice's turn
        if(isAlice){
            int acc = 0;
            for(int t = 0; t < 3; t++){
                if(i+t >= stones.length) break;
                acc+=stones[t+i];
                res = Math.max(res, acc + helper(stones, i+t+1, false));
            }
        } else {
            // bob's turn, need to minimize alice's profit
            int acc = 0;
            for(int t = 0; t < 3; t++){
                if(i+t >= stones.length) break;
                acc-=stones[t+i]; // key: use substraction... don't use +=. the goal is to find the difference between their scores
                res = Math.min(res, acc + helper(stones, i+t+1, true));
            }
        }

        tab[i][isAlice ? 0 : 1] = res;

        return res;
    
    }
}