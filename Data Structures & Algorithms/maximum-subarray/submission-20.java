class Solution {
    public int maxSubArray(int[] nums) {
        /*
        intuition:

        :'D greedy way not dp way...

        at position i, there are few possibilities
        -> cursum < 0
            - It's only going to decreate the total sum, therefore restart the max from nums[i]
        -> cursum > 0
            - curSum + nums[i] < nums[i] (e.g. when it's negative), then you'd rather abandon what you had before
        */

        int curMax = nums[0], curSum = 0;
        for(int n : nums){
            if(curSum < 0) curSum = 0;
            curSum += n;
            curMax = Math.max(curMax, curSum);
        }

        return curMax;
    }
}
