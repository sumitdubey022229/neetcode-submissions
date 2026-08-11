class Solution {
    public int rob(int[] nums) {
        if(nums.length==1)
            return nums[0];
        
        int[] dpF = new int[nums.length];
        int[] dpL = new int[nums.length+1];
        dpF[1] = nums[0];
        
        for(int i=1;i<nums.length-1;i++){
            dpF[i+1] = Math.max(dpF[i],dpF[i-1]+nums[i]);
        }
        for(int i=1;i<nums.length;i++){
            dpL[i+1] = Math.max(dpL[i],dpL[i-1]+nums[i]);
        }

        return Math.max(dpF[nums.length-1],dpL[nums.length]);
    }

}