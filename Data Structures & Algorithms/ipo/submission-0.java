class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        /*
        intuition:
        1. can have at least k projects before IPO

        want: maximize total capital after finishing at most k distinct projects

        capital[i] = cost
        profits[i] = gaining
        w = cash

        for a proj i
        -> w needs to be > capital[i] (no need to subtract)
        -> the profits[i] adds to w
        -> for k prjects selected, maximize (w + profits[i])

        if we have int[]{profits[i], capital[i]} in queue, with sorting on max profits
        we need to make sure capital[i] < w at the same time
        so i will opt for a maxHeap (on profits) + minHeap (on capital) approach. cause' after finishing, it's possible one can start a better project
        Until you get k projects, you make sure every selection you chooses the max profit

        will follow this hunch for now
        
        */


        int n = profits.length;
        PriorityQueue<int[]> maxProfitHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        PriorityQueue<int[]> minCapitalHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        
        for(int i = 0; i < n; i++) {
            if(capital[i] > w){
                minCapitalHeap.offer(new int[]{profits[i], capital[i]});
            } else {
                maxProfitHeap.offer(new int[]{profits[i], capital[i]});
            }
        }

        int count = 0;
        int maxCapital = w;
        while(count < k){
            if(maxProfitHeap.isEmpty()) break; // can't continue anything now

            // get the max profit of this run
            maxCapital += maxProfitHeap.poll()[0];
            count++;
            
            // check if anythign in the minCapital can be moved to maxProfit again after gaining
            while(!minCapitalHeap.isEmpty() && minCapitalHeap.peek()[1] <= maxCapital){
                maxProfitHeap.offer(minCapitalHeap.poll());
            }
        }


        return maxCapital;
    }


}







