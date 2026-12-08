class Solution {
    /*
    intuition

    bottom-up version

    */

    int[][] tab;
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        tab = new int[coins.length + 1][amount+1];

        for(int i = 0; i <= coins.length; i++) tab[i][0] = 1;
        
        for(int i = coins.length - 1; i >= 0; i--){
            for(int j = 0; j <= amount; j++){
                if(j < coins[i]) continue;
                tab[i][j] += tab[i+1][j] + tab[i][j - coins[i]];
            }
        }

        return tab[0][amount];
    }


}
