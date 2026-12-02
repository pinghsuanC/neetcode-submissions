class Solution {
    int TARGET;
    boolean res;
    public boolean makesquare(int[] matchsticks) {
        /*
        intuition:

        use all sticks
        no breaking stick, but can add them up
        each matchstick must be used exactly once

        want: can you make the square?
        
        */

        int total = Arrays.stream(matchsticks).sum();
        int max =  Arrays.stream(matchsticks).max().getAsInt();
        if(total % 4 != 0) return false;
        TARGET = total / 4;
        if(max > TARGET) return false;
        
        Arrays.sort(matchsticks);

        


        helper(matchsticks, new boolean[matchsticks.length], 0, 0);
        return res;
    }

    public void helper(int[] sticks, boolean[] taken, int acc, int bags){
        if(bags == 4) {
            res = true;
            return;
        }
        if(res) return; // plurge after finding 1 answer

        for(int i = 0; i < sticks.length; i++){
            if(taken[i]) continue;
            int newAcc = sticks[i] + acc;
            if(newAcc > TARGET) continue;
            if(newAcc < TARGET){
                taken[i] = true;
                helper(sticks, taken, newAcc, bags);
                taken[i] = false;
            }
            if(newAcc == TARGET){
                taken[i] = true;
                helper(sticks, taken, 0, bags+1);
                taken[i] = false;
            }
        }
        
    }

}