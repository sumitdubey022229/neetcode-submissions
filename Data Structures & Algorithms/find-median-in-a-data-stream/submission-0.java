class MedianFinder {
    public PriorityQueue<Integer> maxHeap ;
    public PriorityQueue<Integer> minHeap ;
    public MedianFinder() {
        maxHeap = new PriorityQueue<Integer>((a,b)->b-a);
        minHeap = new PriorityQueue<Integer>((a,b)->a-b);
    }
    
    public void addNum(int num) {
        if(maxHeap.size()==minHeap.size()){
            if(maxHeap.size()!=0){
                if(num<maxHeap.peek()){
                    int top = maxHeap.poll();
                    maxHeap.offer(num);
                    minHeap.offer(top);
                }else{
                    minHeap.offer(num);
                }
            }else{
                minHeap.offer(num);
            }
            
        }else{
            if(num<minHeap.peek()){
                maxHeap.offer(num);
            }else{
                maxHeap.offer(minHeap.poll());
                minHeap.offer(num);
            }
        }
    }
    
    public double findMedian() {
        System.out.println(minHeap);
        System.out.println(maxHeap);
        if(maxHeap.size()==minHeap.size()){
            return maxHeap.size()>0?(minHeap.peek()+maxHeap.peek())/2.0:0.0;
        }else{
            return minHeap.peek();
        }
    }
}
