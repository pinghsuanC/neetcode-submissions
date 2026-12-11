class Solution {
    List<List<Integer>> adj;
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        /*
        intuition:
        With edges, can build adjacency graph
        With adj graph, can do dfs (need to exclude the parent to avoid circles)
        
        Find all the possible heights
        Grab the roots with min height 
        
        (maybe record the min height in the middle)
        (possible plunge when the height > cur min)
        
        */

        // build adj graph
        adj = new ArrayList<>();
        Map<Integer, List<Integer>> heightMap = new HashMap<>();
        for(int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for(int[] e : edges){
            int u = e[0], v = e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // begin dfs search
        int minHeight = Integer.MAX_VALUE;
        for(int i = 0; i < n; i++){
            int height = getHeight(i, -1);
            minHeight = Math.min(minHeight, height);
            heightMap.putIfAbsent(height, new ArrayList<>());
            heightMap.get(height).add(i);
        }

        return heightMap.get(minHeight);
    }

    private int getHeight(int node, int parent){

        int hei = 0;

        // get the minimun height of the neighbour

        // no neighbours = 0 in min height
        if(adj.get(node).size() == 0) return 0;

        for(int nei : adj.get(node)){
            // skip parent
            if(nei == parent) continue;
            // get the min height starting from neighobur
            hei = Math.max(hei, getHeight(nei, node));
        }

        // else the min height from neighbours + 1 form current node
        return hei + 1;
    }
}