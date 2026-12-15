class Solution {
    public boolean canJump(int[] nums) {
        /*
        intuition: jump game level 1
        
        basically we take the largest we can go at all the positions
        from back to 0

        */

        int goal = nums.length - 1;
        for(int i = nums.length - 2; i >= 0; i--){
            if(i + nums[i] >= goal){
                goal = i;
            }
        }

        return goal == 0;
    }
}
