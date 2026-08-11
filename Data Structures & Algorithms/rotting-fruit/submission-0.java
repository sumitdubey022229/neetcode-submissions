class Solution {
    public int dirs[][] = new int[][]{{0,1},{1,0},{0,-1},{-1,0}};

    public int orangesRotting(int[][] grid) {
        Queue<int[]> queue = new LinkedList<int[]>();
        boolean fresh  = false;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==2){
                    queue.offer(new int[]{i,j});
                }else if(grid[i][j]==1)
                    fresh =true;
            }
        }

        if(!fresh)
            return 0;
        int time = timer(grid,queue);
        for(int[] arr : grid){
            for(int val : arr){
                if(val==1)
                    return -1;
            }
        }
        return time;

    }
    public void printQueue(Queue<int[]> queue){
        for(int[] cord : queue){
            System.out.print(Arrays.toString(cord)+" ");
        }
    }
    public int timer(int[][] grid,Queue<int[]> queue){
        int time = 0;
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int x=0;x<size;x++){
                int[] cord = queue.poll();
                for(int k=0;k<dirs.length;k++){
                    int i = cord[0]+dirs[k][0];
                    int j = cord[1]+dirs[k][1];
                    if(i<0||i>=grid.length||j<0||j>=grid[0].length || grid[i][j]!=1)
                        continue;
                    grid[i][j] =2;
                    queue.offer(new int[]{i,j});
                }
            }
            time++;
        }

        return time>0?time-1:time;
    }
}