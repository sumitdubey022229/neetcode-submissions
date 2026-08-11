class Solution {
    public boolean canJump(int[] nums) {
        int currReach = 0;
        int maxReach = 0;

        for(int i=0;i<nums.length;i++){
            currReach  = i+nums[i];
            maxReach = Math.max(maxReach,currReach);
            if(maxReach>=nums.length-1){
                return true;
            }
            if(i>=maxReach){
                return false;
            }
            
        }
        return false;
    }
}