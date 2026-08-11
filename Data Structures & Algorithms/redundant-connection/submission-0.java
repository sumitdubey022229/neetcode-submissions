class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        
        HashMap<Integer,List<Integer>> adjList = new HashMap<>();

        for(int[] edge: edges){
            adjList.computeIfAbsent(edge[0],k->new ArrayList<Integer>()).add(edge[1]);
            adjList.computeIfAbsent(edge[1],k->new ArrayList<Integer>()).add(edge[0]);
        }



        int[] parent = new int[adjList.size()];
        for(int i=0;i<parent.length;i++){
            parent[i] = i;
        }

        for(int[] edge: edges){
            int a = edge[0]-1;
            int b = edge[1]-1;

            if(find(a,parent)!=find(b,parent)){
                union(a,b,parent);
            }else{
                return edge;
            }
        }

        return edges[0];
    }

    public int find(int i, int[] parent){
        if(parent[i]==i){
            return parent[i];
        }
        return find(parent[i],parent);
    }

    public void  union(int a, int b,int[] parent){
        int parentA = find(a,parent);
        int parentB = find(b,parent);


        parent[parentA] = parent[parentB];
    }
}
