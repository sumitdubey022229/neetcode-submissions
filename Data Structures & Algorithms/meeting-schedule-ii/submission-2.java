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
    public int minMeetingRooms(List<Interval> intervals) {
        List<List<Interval>> schedule = new ArrayList<>();
        PriorityQueue<Interval> queue = new PriorityQueue<Interval>((in1,in2)->in1.start-in2.start);

        if(intervals.size()<1)
            return 0;
        for(Interval i : intervals){
            queue.offer(i);
        }

        addToSchedule(queue.poll(),schedule);
        
        while(!queue.isEmpty()){
            Interval next = queue.poll();
            boolean newDay = true;
            for(List<Interval> day : schedule){
                if(day.get(day.size()-1).end<=next.start){
                    day.add(next);
                    newDay = false;
                    break;
                }
            }
            if(newDay)
                addToSchedule(next,schedule);
            // printSchedule(schedule);
        }

        return schedule.size();

    }

    public void printSchedule(List<List<Interval>> schedule){
        for(List<Interval> day : schedule){
            for(Interval in : day){
                System.out.print("[" + in.start + "," + in.end + "] ");
            }
            System.out.println();
        }

        System.out.println("-----------------------------");

    }

    public void addToSchedule(Interval in,List<List<Interval>> schedule){
        List<Interval> l = new ArrayList<>();
        l.add(in);
        schedule.add(l);
    }
}



