class Solution {
    private int parent[];

    private int findAbsoluteParent(int index) {
        if (parent[index] == index) // Every Node is there own parent by default
            return index;

        parent[index] = findAbsoluteParent(parent[index]); // Find absolute parent by travelling up family tree
        return parent[index];
    }

    private void assignParent(int x, int y) {
        int parentOfX = findAbsoluteParent(x); 
        int parentOfY = findAbsoluteParent(y);

        if (parentOfX != parentOfY) // If both have different parents then make one parent of another
            parent[parentOfX] = parentOfY;
    }

    public int[] findRedundantConnection(int[][] edges) {
        parent = new int[edges.length + 1];
        for (int i = 1; i <= edges.length; i++) 
            parent[i] = i; // making each one of index there own parent
        
        for (int[] edge : edges)
            if (findAbsoluteParent(edge[0]) == findAbsoluteParent(edge[1])) // if both have same parent then this edge is extra
                return edge;
            else
                assignParent(edge[0], edge[1]); // make one of them as parent
        return null;
    }
}