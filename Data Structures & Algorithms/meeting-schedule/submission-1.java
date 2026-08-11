/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {

        PriorityQueue<Interval> queue = new PriorityQueue<Interval>((in1,in2)->in1.start-in2.start);

        for(Interval i : intervals){
            queue.offer(i);
        }

        Interval prev = queue.poll();
        while(!queue.isEmpty()){
            Interval next = queue.poll();
            

            if(next.start<prev.end)
                return false;
            prev = next;
        }

        return true;
    }
}
