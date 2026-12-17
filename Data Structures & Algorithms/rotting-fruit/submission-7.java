class Solution {
    int[][] directions = new int[][]{
        {1, 0}, {0, 1}, {-1, 0}, {0, -1}
    };
    public int orangesRotting(int[][] grid) {
        /*
        intuition:

        reviewing graph theory, BFS classic for Rotting fruit
        use each of the existing rot as a starting point
        each of its neighbour (hori + ver) if it's not an empty cell, add to queue as rotten
        mark them as visited

        also since there can be unreachable fruits, need to confirm the total counts

        can also change the grid directly since it's not forbidden... saves memory
        
        */

        Queue<int[]> queue = new ArrayDeque<>();
        int m = grid.length,  n = grid[0].length, fresh = 0;
        
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 2) queue.offer(new int[]{i, j});
                if(grid[i][j] == 1) fresh++;
            }
        }

        int t = 0;
        int countRotten = 0;
        while(!queue.isEmpty()){
            int size = queue.size();
            boolean hasNext = false;
            for(int k = 0; k < size; k++){
                int[] item = queue.poll();
                for(int[] dir : directions){
                    int i = item[0] + dir[0];
                    int j = item[1] + dir[1];

                    if(i < 0 || j < 0 || i >= m || j >= n) continue;
                    if(grid[i][j] != 1) continue;

                    queue.offer(new int[]{i, j}); // add for next time
                    grid[i][j] = 2; // rot the fruit
                    countRotten++;
                    hasNext = true;
                }
            }
            if(hasNext) t++;
        }

        return fresh == countRotten ? t : -1;
    }
}
