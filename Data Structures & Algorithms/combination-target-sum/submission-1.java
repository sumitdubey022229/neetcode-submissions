class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        
        List<List<Integer>> result = new ArrayList<>();

        calculateCombinations(nums,target,new ArrayList<>(),result,0);
        return result;
    }

    public void calculateCombinations(int[] nums,int target,List<Integer> currList,List<List<Integer>> result,int i){
        if(target<0||i>nums.length-1){
            return;
        }
        if(target==0){
            result.add(new ArrayList<Integer>(currList));
            return;
        }

        currList.add(nums[i]);
        calculateCombinations(nums,target-nums[i],currList,result,i);
        currList.remove(currList.size()-1);
        calculateCombinations(nums,target,currList,result,i+1);

    }
}
