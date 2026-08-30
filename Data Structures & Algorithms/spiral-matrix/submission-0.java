class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int rowStart = 0, rowEnd = matrix.length - 1;
        int colStart = 0, colEnd = matrix[0].length - 1;
        int n = matrix.length * matrix[0].length;
        ArrayList<Integer> res = new ArrayList<>();
        while (res.size() != n) {
            for (int i = colStart; i <= colEnd; i++) {
                res.add(matrix[rowStart][i]);
            }
            if (res.size() == n)
                return res;
            // System.out.println(" after 1  - " + res);
            rowStart++;
            for (int i = rowStart; i <= rowEnd; i++) {
                res.add(matrix[i][colEnd]);
            }
            if (res.size() == n)
                return res;
            // System.out.println(" after 2  - " + res);

            colEnd--;

            for (int i = colEnd; i >= colStart; i--) {
                res.add(matrix[rowEnd][i]);
            }
            if (res.size() == n)
                return res;
            // System.out.println(" after 3  - " + res);

            rowEnd--;
            for (int i = rowEnd; i >= rowStart; i--) {
                res.add(matrix[i][colStart]);
            }
            if (res.size() == n)
                return res;
            // System.out.println(" after 4  - " + res);

            colStart++;
        }
        return res;
    }
}