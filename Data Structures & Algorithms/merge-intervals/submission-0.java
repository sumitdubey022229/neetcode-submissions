class Solution {
    public int[][] merge(int[][] intervals) {
        
        PriorityQueue<int[]>  pq= new PriorityQueue<>((in1,in2)->in1[0]-in2[0]);

        for(int[] in:intervals){
            pq.offer(in);
        }

        ArrayList<int[]> answer = new ArrayList<>();
        answer.add(pq.poll());

        while(!pq.isEmpty()){
            int[] in = pq.poll();

            if(isNotOverlapping(answer,in)){
                answer.add(in);
            }else{
                answer.get(answer.size()-1)[1] =Math.max(answer.get(answer.size()-1)[1],in[1]);
            }

        }

        return answer.toArray(new int[answer.size()][]);
    }

    public boolean isNotOverlapping(List<int[]> answer, int[] newIn){
        if(newIn[0]<=answer.get(answer.size()-1)[1]){
            return false;
        }
        return true;
    }
}