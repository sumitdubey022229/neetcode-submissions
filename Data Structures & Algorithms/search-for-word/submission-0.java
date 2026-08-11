class Solution {
    public static int[][] dirs = new int[][] { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[i].length;j++){
                if(board[i][j] == word.charAt(0)&&helper(board, word, i, j, new boolean[board.length][board[i].length])){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean helper(char[][] board, String word, int row, int col, boolean[][] set) {
        
        if (word.length() == 0) {
            return true;
        }
        if (checkValid(board,row,col,set)||board[row][col] != word.charAt(0))
            return false;
        // System.out.println(" row "+ row + " col "+ col  + " set "+set);
        
        set[row][col]=true;
        boolean ans=false;
        for (int i = 0; i < 4; i++) {
            int nrow = row + dirs[i][0];
            int ncol = col + dirs[i][1];
            
            if(helper(board, word.substring(1), nrow, ncol,set))
                return true;
        }
        set[row][col]=false;

        return false;
    }

    public boolean checkValid(char[][] board, int row, int col,boolean[][] visited) {
        return (row < 0 || row > board.length - 1 || col < 0 || col > board[row].length - 1||visited[row][col]);
    }
}