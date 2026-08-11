class PrefixTree {
    Node root;

    public PrefixTree() {
        root = new Node("");
    }

    class Node {
        Node[] children;
        boolean isLeaf;
        String val;

        public Node(String val) {
            this.val = val;
            this.children = new Node[26];
            isLeaf = false;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Node{");
            sb.append("val='").append(val).append('\'');
            sb.append(", isLeaf=").append(isLeaf);
            sb.append(", children=[");
            for (Node child : children) {
                if (child != null) {
                    sb.append(child.toString());
                }
            }
            if (children.length > 0) {
                sb.setLength(sb.length() - 2); // Remove the trailing comma and space
            }
            sb.append("]");
            sb.append('}');
            return sb.toString();
        }
    }

    public void insert(String word) {
        Node temp = this.root;
        word = word.toLowerCase();

        for (int i = 0; i < word.length();) {
            int s = word.charAt(i) - 'a';
            while (temp.children[s] != null && i < word.length()) {
                temp = temp.children[s];
                i++;
                if (i < word.length())
                    s = word.charAt(i) - 'a';
            }
            if (i < word.length()) {
                s = word.charAt(i) - 'a';
                temp.children[s] = new Node(word.charAt(i) + "");
                i++;
                temp = temp.children[s];
            }
        }
        temp.isLeaf = true;
    }

    public boolean search(String word) {
        word = word.toLowerCase();

        if (this.root == null) {
            return false;
        }
        Node temp = this.root;
        int i = 0;
        while (temp != null && i < word.length()) {
            int s = word.charAt(i) - 'a';
            temp = temp.children[s];
            i++;

        }
        if (i == word.length() && temp != null && temp.isLeaf) {
            return true;
        }
        return false;
    }

    public boolean startsWith(String word) {
        word = word.toLowerCase();
        Node temp = this.root;
        int i = 0;
        while (temp != null && i < word.length()) {
            int s = word.charAt(i) - 'a';
            temp = temp.children[s];
            i++;
        }
        if (i == word.length() && temp != null) {
            return true;
        }
        return false;
    }

    public void print() {
        System.out.println(this.root.toString());
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */