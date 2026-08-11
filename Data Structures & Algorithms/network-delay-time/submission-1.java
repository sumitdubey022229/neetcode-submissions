class Solution {
    class Pair{
        int v;
        int w;
        Pair(int v,int w){
            this.v=v;
            this.w=w;
        }
    }
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<Pair>[] g=new ArrayList[n+1];
        for(int i=1;i<=n;i++){
            g[i]=new ArrayList<>();
        }
        for(int[] t:times){
            int u=t[0];
            int v=t[1];
            int w=t[2];
            g[u].add(new Pair(v,w));
        }
        
        int[] dist=new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> a.w - b.w
        );
        pq.offer(new Pair(k, 0));

        while (!pq.isEmpty()) {
            Pair cur = pq.poll();
            int v= cur.v;
            int t= cur.w;

            if (t > dist[v]) continue;

            for (Pair x : g[v]) {
                if (dist[x.v] > t + x.w) {
                    dist[x.v] = t + x.w;
                    pq.offer(new Pair(x.v, dist[x.v]));
                }
            }
        }

        int ans = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1;
            ans = Math.max(ans, dist[i]);
        }

        return ans;
    }
}