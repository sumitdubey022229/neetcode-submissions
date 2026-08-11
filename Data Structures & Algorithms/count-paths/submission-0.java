class Solution {
    int countPaths = 0;
    int[][] memo;
    public int uniquePaths(int m, int n) {
        memo = new int[m][n];
        for (int[] i : memo) {
            Arrays.fill(i, -1);
        }

        return findPaths(m, n, 0, 0, new boolean[m][n]);
    }

    public int findPaths(int m, int n, int row, int col, boolean[][] vis) {
        if (row == m - 1 && col == n - 1) {
            return 1;
        }
        if (row >= m || col >= n || vis[row][col])
            return 0;

        if (memo[row][col] != -1)
            return memo[row][col];

        vis[row][col] = true;
        int left = findPaths(m, n, row + 1, col, vis);
        int down = findPaths(m, n, row, col + 1, vis);

        vis[row][col] = false;
        memo[row][col] = left + down;
        return memo[row][col];
    }
}
