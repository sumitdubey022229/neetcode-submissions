class Solution {
    public int dirs[][] = new int[][]{{0,1},{1,0},{0,-1},{-1,0}};

    public int maxAreaOfIsland(int[][] grid) {
        int max=0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==1&&!visited[i][j]){
                    int area = bfs(grid,i,j,visited,new int[]{0});
                    max = Math.max(area,max);
                }
                visited[i][j] = true;
            }

        }
        return max;
    }

    public int bfs(int[][] grid,int i,int j,boolean[][] visited,int[] area){
        if(i<0||i>=grid.length||j<0||j>=grid[0].length)
            return 0;
        if(grid[i][j]==0||visited[i][j])
            return 0;
        area[0]++;
        visited[i][j]=true;
        for(int k=0;k<dirs.length;k++){
            int newI = i+dirs[k][0];
            int newJ = j+dirs[k][1];
            bfs(grid,newI,newJ,visited ,area);
        }
        return area[0];
    }
}