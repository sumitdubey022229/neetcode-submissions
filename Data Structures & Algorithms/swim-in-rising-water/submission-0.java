class Solution {
    class Pair {
        int x;
        int y;
        int time;

        Pair(int x, int y, int time) {
            this.x = x;
            this.y = y;
            this.time = time;
        }

        @Override
        public String toString() {
            return "Pair{" +
                    "x=" + x +
                    ", y=" + y +
                    ", time=" + time +
                    '}';
        }
    }
    public int swimInWater(int[][] grid) {
        return findPath(grid);
    }

    public int findPath(int[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.time - b.time);
        int time = 0;
        pq.offer(new Pair(0, 0, time));
        while (!pq.isEmpty()) {
            Pair current = pq.poll();
            // System.out.println(pq + "-----------" + current);
            if (current.x < 0 || current.y < 0 || current.x >= grid.length || current.y >= grid[0].length || visited[current.x][current.y]) {
                continue;
            }
            visited[current.x][current.y] = true;
            time = Math.max(time, grid[current.x][current.y]);

            if (current.x == grid.length - 1 && current.y == grid[0].length - 1) {
                // System.out.println("Reached the end: " + current);
                return time;
            }

            if(current.x + 1 < grid.length) {
                pq.offer(new Pair(current.x + 1, current.y, grid[current.x+1][current.y]));
            }
            if(current.x - 1 >= 0) {
                pq.offer(new Pair(current.x - 1, current.y, grid[current.x-1][current.y]));
            }
            if(current.y + 1 < grid[0].length ) {
                pq.offer(new Pair(current.x, current.y + 1, grid[current.x][current.y + 1]));
            }
            if(current.y - 1 >= 0 ) {
                pq.offer(new Pair(current.x, current.y - 1, grid[current.x][current.y - 1]));
            }
        }

            return -1; // This line should never be reached
    }
}
