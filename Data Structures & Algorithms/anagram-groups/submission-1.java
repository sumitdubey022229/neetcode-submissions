class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();
        
        for(int i=0;i<strs.length;i++){
            char[] ar = strs[i].toCharArray();
            Arrays.sort(ar);
            String s = new String(ar);
            List<String> arr =new ArrayList<String>();
            if(map.containsKey(s)){
               arr = map.get(s);
            }
            arr.add(strs[i]);
            map.put(s,arr);
        }
        // List<List<String>> result = new ArrayList<>();
        // for(Map.Entry<String,List<Integer>> entry : map.entrySet()){
        //     List<String> list = new ArrayList<>();
        //     List<Integer> idx = entry.getValue();
        //     for(int i=0;i<idx.size();i++){
        //         list.add(strs[idx.get(i)]);
        //     }
        //     result.add(list);
        // }

        return new ArrayList<>(map.values());

    }
}
