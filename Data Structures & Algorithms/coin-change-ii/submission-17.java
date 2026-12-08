class Solution {
    /*
    intuition

    - an unlimited number of each coin
    - each value in coins is unique
    
    want: number of distinct combinations that total up to amount

    for each coin, either take it if it's viable, or skip it entirely
    DP (recursion) / backtracking possible

    */

    Integer[][] tab;
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        if(amount == 0) return 1;
        if(coins[0] > amount) return 0;
        tab = new Integer[coins.length][amount+1];

        return helper(coins, 0, amount);
    }

    private int helper(int[] coins, int i, int remaint){
        if(remaint == 0) return 1;
        if(i >= coins.length || remaint < 0) return 0;
        if(tab[i][remaint] != null) return tab[i][remaint];
        
        // take i
        int res = helper(coins, i, remaint-coins[i]);

        // don't take i 
        res+=helper(coins, i+1, remaint);

        tab[i][remaint] = res;

        return res;
    }
}
