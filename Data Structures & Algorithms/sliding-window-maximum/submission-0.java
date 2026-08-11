class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->b.compareTo(a));
        int max=Integer.MIN_VALUE;
        int[] result = new int[nums.length-k+1];
        int start =0;
        for(int i=0;i<nums.length;i++){
            System.out.println("start  "+ start + " end - "+i);
            if(i-start==k){
                Integer first = new Integer(nums[start]);
                pq.remove(first);
                start++;
            }
            pq.add(nums[i]);
            if(i-start+1==k){
            System.out.println("peeq "+pq.peek());
                result[i-k+1] = pq.peek();
            }
            System.out.println("pq "+pq);
        }
    return result;
    }
}
