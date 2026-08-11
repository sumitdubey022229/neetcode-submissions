class Solution {
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Set<String> set = new HashSet<>();
        Arrays.sort(nums);

        calculateCombinations(nums,target,new ArrayList<>(),result,0,set);
        return result;
    }


    public void calculateCombinations(int[] nums,int target,List<Integer> currList,List<List<Integer>> result,int i,Set<String> set){
            System.out.println(" target "+ target + " curr "+currList);
        
        if(target==0){
            Collections.sort(currList);
            String str = currList.stream().map(Object::toString).collect(Collectors.joining("_"));
            if(!set.contains(str)){
                result.add(new ArrayList<Integer>(currList));
                set.add(str);
            }
            return;
        }

        if(target<0||i>nums.length-1){
            return;
        }

        for(int j=i;j<nums.length;j++){
            if(j>i&&nums[j]==nums[j-1]){
                continue;
            }
            if(target-nums[j]<0)
                break;
            currList.add(nums[j]);
            calculateCombinations(nums,target-nums[j],currList,result,j+1,set);
            currList.remove(currList.size()-1);
        }

        

    }
}
