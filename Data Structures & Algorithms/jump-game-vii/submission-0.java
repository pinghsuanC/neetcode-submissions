class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        /*
        intuition:

        conditions:
            i + minJump <= j <= min(i + maxJump, s.length - 1)
            s[j] == '0'
        
        :D i don't understand, will study this one...

        */

        int n = s.length();
        if(s.charAt(n - 1) == '1') return false;

        boolean[] dp = new boolean[n];
        dp[0] = true;
        int count = 0;

        for(int i = 1; i < n; i++){
            if(i >= minJump && dp[i - minJump]){
                count++;
            }
            if(i > maxJump && dp[i - maxJump - 1]){
                count--;
            }
            if(count > 0 && s.charAt(i) =='0'){
                dp[i] = true;
            }
        }

        return dp[n - 1];
    }
}