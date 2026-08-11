class Solution {
    public int countComponents(int n, int[][] edges) {
        if(n<=1){
            return 1;
        }
        HashMap<Integer,List<Integer>> adjList = new HashMap<>();
        int[] parent = new int[n];
        for(int i=0;i<n;i++){
            parent[i] = i;
            adjList.computeIfAbsent(i,k->new ArrayList<Integer>());
        }

        for(int[] edge : edges){
            adjList.computeIfAbsent(edge[0],k->new ArrayList<Integer>()).add(edge[1]);
            adjList.computeIfAbsent(edge[1],k->new ArrayList<Integer>()).add(edge[0]);
        }

        boolean[] visited = new boolean[n];
        int count = 0;
        for(int i=0;i<n;i++){
            if(!visited[i]){
                count++;
                findParent(adjList,i,parent,visited);
            }
        }

        System.out.println(Arrays.toString(parent));
        return count;
    }

    public void union(int first,int sec , int[] parent){
        if(parent[first]==parent[sec]){
            return;
        }
        parent[sec] = parent[first];
    }

    public int getParent(int n,int[] parent){
        if(parent[n]==n){
            return n;
        }
        return getParent(parent[n],parent);
    }

    public void findParent(HashMap<Integer,List<Integer>> adjList, int node, int[] parent, boolean[] vis){
        Queue<Integer>queue = new LinkedList<>();
        queue.offer(node);

        while(!queue.isEmpty()){
            int n = queue.poll();
            vis[n] = true;

            for(int neigh : adjList.get(n)){
                if(!vis[neigh]){
                    queue.offer(neigh);
                    union(node,neigh,parent);
                }
            }
        }
    }

}
