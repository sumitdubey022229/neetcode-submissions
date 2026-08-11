class Solution {
    public boolean validTree(int n, int[][] edges) {
        HashMap<Integer,List<Integer>> adjList = new HashMap<>();
        if(n==1&&edges.length==0)
            return true;
        for(int i=0;i<edges.length;i++){
            adjList.putIfAbsent(edges[i][0], new ArrayList<>());
            adjList.putIfAbsent(edges[i][1], new ArrayList<>());
            adjList.get(edges[i][0]).add(edges[i][1]);
            adjList.get(edges[i][1]).add(edges[i][0]);
        }
        int[] parent = new int[n];
        for(int i=0;i<n;i++){
            parent[i] = i;
        }

        for(int i=0;i<n;i++){
            if(!adjList.containsKey(i)){
                return false;
            }
            List<Integer> neighbors = adjList.get(i);
            for(int j=0;j<neighbors.size();j++){
                int neighbor = neighbors.get(j);
                int parent1 = findParent(i, parent);
                int parent2 = findParent(neighbor, parent);
                if(parent1 == parent2){
                    continue;
                }
                union(i, neighbor, parent);
            }
        }

        System.out.println(Arrays.toString(parent));
        // check for multiple parents
        

        boolean multipleParents = false;
        for(int i=0;i<n;i++){
            if(findParent(i, parent) != findParent(0, parent)){
                multipleParents = true;
                return false;
            }
        }

        int parentNode = findParent(0, parent);
        boolean[] visited = new boolean[n];
        if(hasCycle(0, -1, adjList, visited)){
            return false;
        }
        System.out.println("dvds");

        return edges.length == n-1; 
    }
    public boolean hasCycle(int node, int parentNode, HashMap<Integer,List<Integer>> adjList, boolean[] visited){
        visited[node] = true;
        List<Integer> neighbors = adjList.get(node);
        for(int i=0;i<neighbors.size();i++){
            int neighbor = neighbors.get(i);
            if(!visited[neighbor]){
                if(hasCycle(neighbor, node, adjList, visited)){
                    return true;
                }
            }else if(neighbor != parentNode){
                return true;
            }
        }
        return false;
    }
    public void union(int node1, int node2, int[] parent){
        int parent1 = findParent(node1, parent);
        int parent2 = findParent(node2, parent);
        if(parent1 != parent2){
            parent[parent2] = parent1;
        }
    }

    public int findParent(int node, int[] parent){
        if(parent[node] == node){
            return node;
        }
        return parent[node] = findParent(parent[node], parent);
    }
}
