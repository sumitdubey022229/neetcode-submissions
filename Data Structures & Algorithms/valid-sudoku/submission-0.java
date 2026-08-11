class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> row = new HashMap<>();
        Map<Integer, Set<Character>> col = new HashMap<>();
        Map<String, Set<Character>> box = new HashMap<>();

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                char ch = board[i][j];
                if (ch == '.') continue;

                // Initialize sets if not already
                row.putIfAbsent(i, new HashSet<>());
                col.putIfAbsent(j, new HashSet<>());
                String boxKey = getBoxKey(i, j);
                box.putIfAbsent(boxKey, new HashSet<>());

                // Check for duplicates
                if (row.get(i).contains(ch)) {
                    return false;
                }
                if (col.get(j).contains(ch)) {
                    return false;
                }
                if (box.get(boxKey).contains(ch)) {
                    return false;
                }

                // Add character to sets
                row.get(i).add(ch);
                col.get(j).add(ch);
                box.get(boxKey).add(ch);
            }
        }

        return true;
    }

    private String getBoxKey(int i, int j) {
        return (i / 3) + "-" + (j / 3);
    }
}