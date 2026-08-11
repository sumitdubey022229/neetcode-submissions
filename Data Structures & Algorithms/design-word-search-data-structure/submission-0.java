class WordDictionary {
    TrieNode root;
    public class TrieNode{
        String ch;
        Map<String,TrieNode> children;
        boolean isLeaf;

        public TrieNode(String ch){
            this.ch = ch;
            children = new HashMap<>();
        }

         @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (ch == "=") {
                sb.append("[ROOT]");
            } else {
                sb.append("[").append(ch).append("]");
            }
            if (isLeaf) {
                sb.append("*"); // Mark nodes that complete a word
            }
            return sb.toString();
        }

    }

    public WordDictionary() {
        root = new TrieNode("=");
    }

    private static void printTrieRecursive(TrieNode node, String indent) {
        // Print the current node's representation (using its toString() method)
        System.out.println(indent + node.toString());

        // Recursively print all children with increased indentation
        // Sorting children by character makes the output more readable
        node.children.entrySet().stream()
            .sorted(Map.Entry.comparingByKey())
            .forEach(entry -> {
                printTrieRecursive(entry.getValue(), indent + "  "); // Add two spaces for each level
            });
    }

    public boolean seacrhWordInNode(TrieNode node, String word) {
        if (node == null) {
            return false;
        }
        if(word.length()==0)
            return node.isLeaf;

        while (word.length() > 0) {
            String first = word.substring(0, 1);
            if (first.equals(".")) {
                for (Map.Entry<String, TrieNode> entry : node.children.entrySet()) {

                    if(seacrhWordInNode(entry.getValue(),word.substring(1)))
                        return true;
                }
                return false;
            }else{
                if (node.children.containsKey(first)) {
                    node = node.children.get(first);
                } else {
                    return false;
                }
            }
            word = word.substring(1);
            
        }
        return node.isLeaf;
    }

    public void addWord(String word) {
        TrieNode node = this.root;
        while (word.length() > 0) {
            String first = word.substring(0, 1);
            if (node.children.containsKey(first)) {
                node = node.children.get(first);
            }else{
                TrieNode n = new TrieNode(first);
                node.children.put(first,n);
                node = n;
            }
            word = word.substring(1);
        }
        node.isLeaf = true;
    }

    public boolean search(String word) {
        // System.out.println("Serachc ----  "+word);
        // printTrieRecursive(this.root,"");
        return seacrhWordInNode(this.root,word);
    }
}
