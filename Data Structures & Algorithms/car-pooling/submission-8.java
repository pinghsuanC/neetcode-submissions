class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        /*
        intuition:
        capacity = max one can carry
        pick up from i and drop at j
        locations = kilo meters

        want: true if possible to do, false if impossible
        
        
        The key is when you pick up people you can't exceed the capacity
        and current load + new load = total load, needs to be < capacity

        When you reach a point i, you need to unload any people that has a destination < i
        and then you load the newe people
        and then you continue your trip
        */

        if(trips.length == 0) return true;

        // int[]{num, from, to}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        // int[]{num, to}
        PriorityQueue<int[]> car = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        for(int[] trip : trips) pq.offer(trip);

        int load = 0;
        while(!pq.isEmpty()){
            int[] cur = pq.peek();

            // unload passengers from past destinations
            while(!car.isEmpty() && car.peek()[1] <= cur[1]){
                int[] unload = car.poll();
                load-=unload[0];
            }

            // load new passengers
            while(!pq.isEmpty() && pq.peek()[1] <= cur[1]){
                int[] add = pq.poll();
                load+=add[0];
                car.offer(new int[]{add[0], add[2]});
            }

            if(load > capacity) return false;
        }

        return true;

    }
}




