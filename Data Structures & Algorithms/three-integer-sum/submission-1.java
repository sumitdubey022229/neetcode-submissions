class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        System.out.println(nums);
        Arrays.sort(nums);
        Set<String> duplicates = new HashSet<String>();

        List<List<Integer>> res = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int target = 0-nums[i];
            int start = i+1, end = nums.length-1;
            while(start<end){
                if(target==nums[start]+nums[end]){
                    List<Integer> list = new ArrayList<>();
                    if(!duplicates.contains(nums[i]+"**"+nums[start])){
                        list.add(nums[i]);
                        list.add(nums[start]);
                        list.add(nums[end]);
                        res.add(list);
                        duplicates.add(nums[i]+"**"+nums[start]);
                        duplicates.add(nums[start]+"**"+nums[i]);
                    }
                    
                    start++;end--;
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
