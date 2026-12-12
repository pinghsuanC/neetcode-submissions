class Solution {
    public int countSubstrings(String s) {
        /*
        intuition:
        trying to build bottom-up directly without recursion

        for any string s
        len < 3 -> automatic palindrom
        len == 3 -> only need to check the first and the last

        for any string s, between i and j, substring(i, j) is a palindrom only if both are satified:
            1. substring(i+1, j-1) is a palindrom
            2. head = tail
        */

        int n = s.length(), count = 0;
        boolean[][] dp = new boolean[n][n];
        for(int i = 0; i < n; i++) dp[i][i] = true;

        for(int i = n-1; i >= 0; i--){
            for(int j = i; j < n; j++){
                if(s.charAt(i) != s.charAt(j)) continue;
                if(j - i < 3 || dp[i+1][j-1]) {
                    dp[i][j] = true;
                    count++;
                }
                
            }
        }

        return count;
    }
}
