class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> Double.compare(distance(a),distance(b)));
        for(int[] point : points){
            pq.add(point);
        }
        int[][] res = new int[k][2];
        for(int i=0;i<k;i++){
            res[i] = pq.poll();
        }
        return res;
    }

     public double distance(int[] point){
        return Math.sqrt(point[0]*point[0]+point[1]*point[1]);
    }
}