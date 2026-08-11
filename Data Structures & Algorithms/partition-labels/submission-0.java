class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<String, Integer> map = new HashMap<>();
        int i=0;
        for (char c : s.toCharArray()) {
            String ch = c + "";
            map.put(ch, i);
            i++;
        }
        System.out.println(" map "+map);
        ArrayList<Integer> list = new ArrayList<>();
        int lastIndex = 0, index = 0,start=0;
        for (char c : s.toCharArray()) {
            String ch = c + "";
            System.out.println(" ch "+ ch + " index "+ index + "  last I"+ lastIndex );
            if (index > lastIndex) {

                list.add(index-start);
                start = index;
                lastIndex = index;
            }
            lastIndex = Math.max(lastIndex,map.get(ch));
            index++;

        }
        list.add(index-start);
        return list;
    }
}
