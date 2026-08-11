/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }

        Node clonedNode = new Node(node.val);
        Map<Node, Node> map = new HashMap<>();

        Queue<Node> queue = new LinkedList<>();
        queue.add(node);
        map.put(node, clonedNode);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            System.out.println(map);
            for (Node neighbor : current.neighbors) {
                if (!map.containsKey(neighbor)) {
                    Node neighborClone = new Node(neighbor.val);
                    map.put(neighbor, neighborClone);
                    queue.add(neighbor);
                }
                map.get(current).neighbors.add(map.get(neighbor));
            }
        }
        return clonedNode;  
    }
}