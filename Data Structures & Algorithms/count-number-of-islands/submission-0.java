class Solution {
    public int dirs[][] = new int[][]{{0,1},{1,0},{0,-1},{-1,0}};
    public int numIslands(char[][] grid) {
        int islands = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]=='1'&&!visited[i][j]){
                    bfs(grid,i,j,visited);
                    islands++;
                }
                visited[i][j] = true;
            }

        }
        return islands;
    }


    public void bfs(char[][] grid,int i,int j,boolean[][] visited){

        if(i<0||i>=grid.length||j<0||j>=grid[0].length)
            return;
        if(grid[i][j]=='0'||visited[i][j])
            return;
        visited[i][j]=true;
        for(int k=0;k<dirs.length;k++){
            int newI = i+dirs[k][0];
            int newJ = j+dirs[k][1];
            bfs(grid,newI,newJ,visited);
        }
    }
}