class Solution {
    public int leastInterval(char[] tasks, int n) {
        if (tasks == null || tasks.length == 0) return 0;
        if (n == 0) return tasks.length;

        Map<Character, Integer> freq = new HashMap<>();
        for (char c : tasks) freq.put(c, freq.getOrDefault(c, 0) + 1);

        // max-heap by remaining count
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int count : freq.values()) maxHeap.offer(count);

        // cooldown queue: pairs [remainingCount, readyTime]
        Deque<int[]> cooldown = new ArrayDeque<>();
        int time = 0;

        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {
            time++;
            if (!maxHeap.isEmpty()) {
                int remain = maxHeap.poll() - 1;
                if (remain > 0) {
                    // will be available after n intervals -> ready at time + n + 1
                    cooldown.offer(new int[]{remain, time + n});
                }
            }

            // if a task at front of cooldown is ready, push it back into heap
            if (!cooldown.isEmpty() && cooldown.peekFirst()[1] == time) {
                maxHeap.offer(cooldown.pollFirst()[0]);
            }
        }
        return time;
    }

    class Task{
        String id;
        int lastExecuted;
        int count;

        public Task(String id, int lastExecuted,int count){
            this.id = id;
            this.lastExecuted=lastExecuted;
            this.count=count;
        }

        @Override
        public String toString() {
            return "Task{" +
                    "id='" + id + '\'' +
                    "lastExecuted=" + lastExecuted +
                    ", count=" + count +
                    '}';
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Task task = (Task) o;
            return lastExecuted == task.lastExecuted && count == task.count && Objects.equals(id, task.id);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, lastExecuted, count);
        }
    }


}