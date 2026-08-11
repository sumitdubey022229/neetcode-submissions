class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;
        
        // sort by end time (greedy key)
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        
        int erased = 0;
        int lastEnd = intervals[0][1];
        
        for (int i = 1; i < intervals.length; i++) {
            // if current starts before last ends, they overlap
            if (intervals[i][0] < lastEnd) {
                erased++;
            } else {
                // no overlap, keep this interval
                lastEnd = intervals[i][1];
            }
        }
        return erased;
    }
}