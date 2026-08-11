class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        
        // create query objects with original index
        Integer[] queryIndices = new Integer[queries.length];
        for (int i = 0; i < queries.length; i++) queryIndices[i] = i;
        Arrays.sort(queryIndices, (i, j) -> Integer.compare(queries[i], queries[j]));
        
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> 
            Integer.compare(a[1] - a[0], b[1] - b[0]));
        
        int[] result = new int[queries.length];
        Arrays.fill(result, -1);
        
        int j = 0;
        for (int idx : queryIndices) {
            int query = queries[idx];
            
            // add all intervals that start <= query
            while (j < intervals.length && intervals[j][0] <= query) {
                minHeap.offer(intervals[j]);
                j++;
            }
            
            // remove intervals that don't contain query
            while (!minHeap.isEmpty() && minHeap.peek()[1] < query) {
                minHeap.poll();
            }
            
            if (!minHeap.isEmpty()) {
                result[idx] = minHeap.peek()[1] - minHeap.peek()[0] + 1;
            }
        }
        
        return result;
    }
}