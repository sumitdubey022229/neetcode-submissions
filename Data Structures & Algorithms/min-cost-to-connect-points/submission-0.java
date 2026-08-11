class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        if (n <= 1) return 0;
        
        // min-heap: [cost, point index]
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        boolean[] visited = new boolean[n];
        
        pq.offer(new int[]{0, 0}); // start from point 0 with cost 0
        int totalCost = 0;
        int edgeCount = 0;
        
        while (!pq.isEmpty() && edgeCount < n) {
            int[] curr = pq.poll();
            int cost = curr[0];
            int u = curr[1];
            
            if (visited[u]) continue;
            
            visited[u] = true;
            totalCost += cost;
            edgeCount++;
            
            // add all edges from u to unvisited points
            for (int v = 0; v < n; v++) {
                if (!visited[v]) {
                    int dist = Math.abs(points[u][0] - points[v][0]) + 
                               Math.abs(points[u][1] - points[v][1]);
                    pq.offer(new int[]{dist, v});
                }
            }
        }
        
        return totalCost;
    }
}