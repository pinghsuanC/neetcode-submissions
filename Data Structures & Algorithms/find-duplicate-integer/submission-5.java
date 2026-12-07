class Solution {
    public int findDuplicate(int[] nums) {
        /*
        intuition: 
        interger in the arraty is in the range [1, n] inclusive
        so if we have int[n+1],, arr[i] can indicate whether i exsits
        can easily be done with a Set + a loop, which will be O(n) space + O(time)
        but the followup wants O(1) extra space & probably no sorting either


        If we don't modify the array
        We need a way to store what number has been met before basically
        So if arr[i] stores the index of its next value?

        arr[1] = 2 (value 1 points to value 2)
        arr[2] = 3 (value 2 points to value 3)
        arr[3] = 4 (value 3 points to value 4)
        arr[4] = 4 (value 4 points to value 4)

        notice that both arr[3] aand arr[4] points to value 4
        what if we have it reversed

        arr[2] = 1
        arr[3] = 2
        arr[4] = 3
        arr[4] = 4 but arr[4] already equals to 3, therefore 4 is the answer
        ^ i think i will try this approach

        */

        int n = nums.length;

        int[] map = new int[n+1];
        
        for(int i = 0; i < n; i++){
            if(map[nums[i]-1] != 0) return nums[i]; 
            map[nums[i]-1] = 1;
        }

        return -1;
    }
}
