class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int m = heights.length;
        int n = heights[0].length;

        int[][] pacific = new int[m][n];
        int[][] atlantic = new int[m][n];
        Arrays.fill(pacific[0], 1);
        Arrays.fill(atlantic[m - 1], 1);
        for(int i = 0; i < m; i++) {
            pacific[i][0] = 1;
        }
        for(int j = 0; j < m; j++) {
            atlantic[j][n - 1] = 1;
        }
        Queue<int[]> pacificQueue = new LinkedList<>();
        Queue<int[]> atlanticQueue = new LinkedList<>();
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(pacific[i][j] == 1) {
                    pacificQueue.offer(new int[]{i, j});
                }
                if(atlantic[i][j] == 1) {
                    atlanticQueue.offer(new int[]{i, j});
                }
            }
        }
        bfs(pacificQueue, pacific, heights, m, n, directions);
        bfs(atlanticQueue, atlantic, heights, m, n, directions);
        List<List<Integer>> result = new ArrayList<>();
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(pacific[i][j] == 1 && atlantic[i][j] == 1) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }
        return result;
    }

    public void bfs(Queue<int[]> queue, int[][] ocean, int[][] heights, int m, int n, int[][] directions) {
        while(!queue.isEmpty()) {
            int[] cell = queue.poll();
            for(int[] dir : directions) {
                int x = cell[0] + dir[0];
                int y = cell[1] + dir[1];
                if(x >= 0 && x < m && y >= 0 && y < n && ocean[x][y] == 0 && heights[x][y] >= heights[cell[0]][cell[1]]) {
                    ocean[x][y] = 1;
                    queue.offer(new int[]{x, y});
                }
            }
        }
    }
}