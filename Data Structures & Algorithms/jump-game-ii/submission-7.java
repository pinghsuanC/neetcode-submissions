class Solution {
    public int jump(int[] nums) {
        /*
        intuition:

        nums[i] = maxLen a jump can happen
        get: min number of jumps to reach the last position
        

        min # = maximize all the jumps
        there is always going to be a valid answer
        nums[0] is determined, then it's the issue of what's maximized in the next step
        */
        int count = 0, n = nums.length;
        int start = 0, end = 0;

        while(end < n - 1){
            int farthest = 0;
            for(int i = start; i <= end; i++){
                farthest = Math.max(farthest, i + nums[i]);
            }
            start = end + 1;
            end = farthest;
            count++;
        }

        return count;
    }
}
