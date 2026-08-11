class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int[] pre : prerequisites) {
            graph.computeIfAbsent(pre[0], k -> new ArrayList<>()).add(pre[1]);
        }
        boolean[] visited = new boolean[numCourses];
        boolean[] recStack = new boolean[numCourses];
        for (int course = 0; course < numCourses; course++) {
            if (isCyclic(course, graph, visited, recStack)) {
                return false;
            }
            visited[course] = true;
            recStack[course] = false;
        }
        return true;
    }

    private boolean isCyclic(int course, Map<Integer, List<Integer>> graph, boolean[] visited, boolean[] recStack) {
        if (recStack[course]) {
            return true;
        }
        if (visited[course]) {
            return false;
        }
        recStack[course] = true;
        List<Integer> neighbors = graph.getOrDefault(course, new ArrayList<>());
        for (int neighbor : neighbors) {
            if (isCyclic(neighbor, graph, visited, recStack)) {
                return true;
            }
        }
        recStack[course] = false;
        return false;
    }
}