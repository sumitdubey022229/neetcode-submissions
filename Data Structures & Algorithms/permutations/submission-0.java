class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();

        permutation(nums,new ArrayList<>(),new HashSet<>(),res);

        return res;

    }

    public void permutation(int[] nums,List<Integer> list,Set<Integer> curr,List<List<Integer>> result){
        // System.out.println(" curr "+list);
        if(list.size()==nums.length){
            result.add(new ArrayList<>(list));
        }

        for(int i=0;i<nums.length;i++){
            if(!curr.contains(nums[i])){
                list.add(nums[i]);
                curr.add(nums[i]);
                permutation(nums,list,curr,result);
                curr.remove(new Integer(nums[i]));
                list.remove(list.size()-1);
            }
            
        }
    }
}