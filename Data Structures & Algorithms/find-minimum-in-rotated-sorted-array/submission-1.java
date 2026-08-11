class Solution {
    public int findMin(int[] nums) {
        int start=0,end = nums.length-1;
        while(start<=end){
            int mid = (end+start)/2;
            // if(mid>0&&nums[mid-1]>)
            if(mid>0&&mid<nums.length-1&&nums[mid]<nums[mid-1]&&nums[mid]<nums[mid+1])
                return nums[mid];
            if(nums[mid]>nums[end]){
                start = mid+1;
            }else if(nums[mid]<nums[start]){
                end = mid-1;
            }else{
                return nums[start];
            }
        }
        return nums[start];
    }
}
