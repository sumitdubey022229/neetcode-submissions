class Solution {
    public int rob(int[] nums) {
        int[] memo = new int[nums.length];
        Arrays.fill(memo,-1);
        return Math.max(robAll(nums,0,memo),robAll(nums,1,memo));
    }

    public int robAll(int[] nums ,int curr,int[] memo){
        if(curr>=nums.length){
            return 0;
        }
        if(memo[curr]!=-1)
            return memo[curr];
        // System.out.println(" curr "+ curr+ " sdcsad " + (curr==-1));

        memo[curr] = Math.max(robAll(nums,curr+2,memo),robAll(nums,curr+3,memo))+nums[curr] ;
        return memo[curr];
    }
}
