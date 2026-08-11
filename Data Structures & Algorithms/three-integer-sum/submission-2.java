class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        System.out.println(nums);
        Arrays.sort(nums);
        Set<String> duplicates = new HashSet<String>();

        List<List<Integer>> res = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if (i > 0 && nums[i] == nums[i-1]) {
                continue;
            }
            int target = 0-nums[i];
            int start = i+1, end = nums.length-1;
            while(start<end){
                if(target==nums[start]+nums[end]){
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[start]);
                    list.add(nums[end]);
                    res.add(list);
                    start++;end--;  
                    while(start<end&&nums[start-1]==nums[start]){
                        start++;
                    }
                }
                else if(target>nums[start]+nums[end]){
                    start++;
                }else{
                    end--;
                }
            }
        }
        return res;
    }
}
