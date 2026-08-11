class Solution {
    public int longestConsecutive(int[] nums) {
        TreeSet<Integer> set = new TreeSet<>();
        if(nums==null||nums.length==0)
            return 0;
        // map.put(nums[0],1);
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int max=1;
        int start=0,end=0;
        int n = set.size();
        System.out.println(set);
        int prev = set.pollFirst();
        while(!set.isEmpty()&&end<n){
        // System.out.println(" prev "+prev + " -- start "+start + " end "+end);
            if(prev+1==set.first()){
                prev = set.pollFirst();
                end++;
                max = Math.max(max,end-start+1);
            }else{
                start = end;
                end =start;
                prev = set.pollFirst();
                max = Math.max(max,end-start+1);
            }
        // System.out.println(" prev "+prev + " -- start "+start + " end "+end);
        }
        
        return max;
    }
}
