class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        findSubsets(nums, 0, new ArrayList<>(), res, new HashSet<String>());

        return res;
    }

    static void findSubsets(int[] nums, int idx, List<Integer> curr, List<List<Integer>> res, Set<String> set) {

        String result = curr.stream()
                .map(String::valueOf) // Convert each Integer to String
                .collect(Collectors.joining("^")); // Join with delimiter
        if (!set.contains(result)) {
            set.add(result);
            ArrayList<Integer> list = new ArrayList<>();
            list.addAll(curr);
            res.add(list);
        }
        if (idx >= nums.length || curr.size() == nums.length)
            return;
        for (int i = idx; i < nums.length; i++) {
            curr.add(nums[i]);
            findSubsets(nums, i + 1, curr, res,set);
            curr.remove(curr.size() - 1);
        }
    }
}
