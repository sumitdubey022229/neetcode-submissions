class Solution {
    public static final int[][] dirs = new int[][]{{0,1},{0,-1},{1,0},{-1,0}};
    static class TrieNode{
        TrieNode[] children;
        String word;

        TrieNode(){
            this.children =new TrieNode[26];
            this.word = null;
        }
        
    }
    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        createTrie(words, root);

        List<String> result = new ArrayList<>();
        boolean[][] visited = new boolean[board.length][board[0].length];

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                helper(board, i, j, root, result, visited);
            }
        }
        return result;
    }
    public  static void printTrie(TrieNode node, String currentPath) {
    // Base case: if current node is a leaf, print currentPath
    if (node.word != null) {
        System.out.println(currentPath);
    }

    // Recursively traverse all children
    for (int i = 0; i < 26; i++) {
        if (node.children[i] != null) {
            char ch = (char) (i + 'a');
            printTrie(node.children[i], currentPath + ch);
        }
    }
}
public static void helper(char[][] board, int i, int j, TrieNode node, List<String> result, boolean[][] visited) {
    if (i < 0 || j < 0 || i >= board.length || j >= board[0].length) return;
    if (visited[i][j]) return;

    char ch = board[i][j];
    int idx = ch - 'a';
    TrieNode next = node.children[idx];
    if (next == null) return;

    if (next.word != null) {
        result.add(next.word);
        next.word = null; // avoid duplicate additions
    }

    visited[i][j] = true;
    for (int k = 0; k < dirs.length; k++) {
        helper(board, i + dirs[k][0], j + dirs[k][1], next, result, visited);
    }
    visited[i][j] = false;
    }

    public static void createTrie(String[] words, TrieNode root){
        for (String word : words) {
            TrieNode temp = root;
            for (int k = 0; k < word.length(); k++) {
                int idx = word.charAt(k) - 'a';
                if (temp.children[idx] == null) temp.children[idx] = new TrieNode();
                temp = temp.children[idx];
            }
            temp.word = word;
        }
    }
}
