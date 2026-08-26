class Solution {
    int[][] dirs = new int[][] { { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 } };
    int max = 0;
    int[][] memo;

    public int longestIncreasingPath(int[][] matrix) {
        memo = new int[matrix.length][matrix[0].length];
        for (int[] i : memo) {
            Arrays.fill(i, -1);
        }
        int max1 = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                int val = dfs(matrix, i, j, matrix.length, matrix[0].length);
                max1 = Math.max(val,max1);
            }
        }

        return max1+1;
    }

    public int dfs(int[][] mat, int i, int j, int n, int m) {
        // System.out.println(" i - " + i + " j " + j + " curr " + max);
        if (i >= n || j >= m || i < 0 || j < 0)
            return 0;

        if (memo[i][j] != -1)
            return memo[i][j];

        int maxI = 0;
        for (int[] dir : dirs) {
            int newI = dir[0] + i;
            int newJ = dir[1] + j;
            if (newI >= n || newJ >= m || newI < 0 || newJ < 0)
                continue;
            if (mat[i][j] < mat[newI][newJ]) {
                int val = 1 + dfs(mat, newI, newJ, n, m);
                maxI = Math.max(maxI, val);
            }
        }
        max = Math.max(max, maxI);
        return memo[i][j] = maxI;
    }
}