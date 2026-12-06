class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        /*
        intuition: sliding window...
        size k

        with l, r, when it slides, need to add r+1 and pop l
        
        -> l = 0, r = max(l+k, nums.length - 1)
        -> get the max between l and r, x
        -> while r < n
            -> x is the cur max, record x
            -> need to include r+1
                x = max(x, r+1)
                r++
                if(x == r+1) {
                then don't need to check l, just do l++
                    continue
                }
            -> else need to manually remove l
                if x == l, search for the max again bewteen l+1 and r
                l++

        */

        int n = nums.length;
        int l = 0, r = l + k - 1, max = nums[l];
        for(int i = l; i <= r; i++) max = Math.max(nums[i], max);
        if(n <= k) return new int[]{max};

        List<Integer> res = new ArrayList<>();
        while(r < n){
            res.add(max);
            r++;
            if(r >= n) break;
            
            // get the r+1
            max = Math.max(nums[r], max);
            
            if(max == nums[r]){
                l++;
                continue;
            }
            
            if(max == nums[l]){
                max = nums[l+1];
                for(int i = l+1; i <= r; i++) max = Math.max(max, nums[i]);
            }

            l++;
        }

        int[] ans = new int[res.size()];
        for(int i = 0; i < res.size(); i++){
            ans[i] = res.get(i);
        }

        return ans;
    }
}
