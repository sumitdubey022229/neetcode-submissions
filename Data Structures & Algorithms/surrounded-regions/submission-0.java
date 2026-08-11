class Solution {
    public void solve(char[][] board) {
        List<int[]> regions = new ArrayList<>();
        int rows = board.length;
        int cols = board[0].length;
        boolean[][] visited = new boolean[rows][cols];
        for(int r = 0; r < rows; r++) {
            for(int c = 0; c < cols; c++) {
                if(board[r][c] == 'O') {
                    List<int[]> region = new ArrayList<>();
                    boolean[] isBorderConnected = new boolean[1];
                    dfs(board, r, c, region, isBorderConnected, visited);
                    if(!isBorderConnected[0]) {
                        regions.addAll(region);
                    }
                }
            }
        }
        for(int[] cell : regions) {
            board[cell[0]][cell[1]] = 'X';
        }
    }

    public void dfs(char[][] board, int r, int c, List<int[]> region, boolean[] isBorderConnected, boolean[][] visited) {
        int rows = board.length;
        int cols = board[0].length;

        if(r < 0 || r >= rows || c < 0 || c >= cols || board[r][c] != 'O' || visited[r][c]) {
            return;
        }

        if(r == 0 || r == rows - 1 || c == 0 || c == cols - 1) {
            isBorderConnected[0] = true;
        }

        visited[r][c] = true; // Mark as visited
        region.add(new int[]{r, c});

        dfs(board, r + 1, c, region, isBorderConnected, visited);
        dfs(board, r - 1, c, region, isBorderConnected, visited);
        dfs(board, r, c + 1, region, isBorderConnected, visited);
        dfs(board, r, c - 1, region, isBorderConnected, visited);
    }
}