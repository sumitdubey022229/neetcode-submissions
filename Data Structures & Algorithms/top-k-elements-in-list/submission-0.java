class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        LinkedHashMap<Integer,Integer> res= map.entrySet().stream()
        .sorted((e1,e2)->e2.getValue().compareTo(e1.getValue())).limit(k).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                (e1, e2) -> e1, LinkedHashMap::new)) ;
        
        return  res.keySet().stream().mapToInt(Number::intValue).toArray();
    }
}
