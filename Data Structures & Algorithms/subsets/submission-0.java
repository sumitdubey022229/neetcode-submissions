class Solution {
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> res = new ArrayList<>();
    
        findSubsets(nums, 0,new ArrayList<>(),res);
        return res;
    }

    static void findSubsets(int[] nums, int idx, List<Integer> curr, List<List<Integer>> res) {
        // System.out.println(" herer "+ idx + " -- "+curr + res);
        
        ArrayList<Integer> list = new ArrayList<>();
        list.addAll(curr);
        res.add(list);
        if(idx>=nums.length||curr.size()==nums.length)
            return;
        for (int i = idx; i < nums.length; i++) {
        // System.out.println(" ins "+ idx + " -- "+i);

            curr.add(nums[i]);
            findSubsets(nums, i + 1, curr, res);
            curr.remove(curr.size()-1);
        }
    }
}