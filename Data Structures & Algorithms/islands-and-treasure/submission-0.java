class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int[] directions = {-1, 0, 1, 0, -1};
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(grid[i][j] == 0){
                    queue.offer(new int[]{i, j});
                    visited[i][j] = true;
                }
            }
        }
        findMindistancetoTreasure(grid, queue, visited, directions);
    }
    public void printQueue(Queue<int[]> queue){
        for(int[] cell : queue){
            System.out.print("[" + cell[0] + "," + cell[1] + "] ");
        }
        System.out.println();
    }

    public void findMindistancetoTreasure(int[][] grid, Queue<int[]> queue, boolean[][] visited, int[] directions){
        int rows = grid.length;
        int cols = grid[0].length;
        int distance = 0;
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i=0;i<size;i++){
                int[] cell = queue.poll();
                int r = cell[0];
                int c = cell[1];
                for(int d=0;d<4;d++){
                    int newRow = r + directions[d];
                    int newCol = c + directions[d+1];
                    if(newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols && !visited[newRow][newCol] && grid[newRow][newCol] !=-1){
                        visited[newRow][newCol] = true;
                        queue.offer(new int[]{newRow, newCol});
                        grid[newRow][newCol] = distance + 1;
                        
                    }
                }
            }
            distance++;
        }
    }
}
