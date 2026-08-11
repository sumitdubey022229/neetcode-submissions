class Solution {
    public List<String> letterCombinations(String digits) {
        Map<Integer,List<String>> map = new HashMap<>();
        map.put(2,Arrays.asList(new String[]{"A","B","C"}));
        map.put(3,Arrays.asList(new String[]{"D","E","F"}));
        map.put(4,Arrays.asList(new String[]{"G","H","I"}));
        map.put(5,Arrays.asList(new String[]{"J","K","L"}));
        map.put(6,Arrays.asList(new String[]{"M","N","O"}));
        map.put(7,Arrays.asList(new String[]{"P","Q","R","S"}));
        map.put(8,Arrays.asList(new String[]{"T","U","V"}));
        map.put(9,Arrays.asList(new String[]{"W","X","Y","Z"}));
        List<String> ans  = new ArrayList<>();


        while(digits.length()>0){
            int digit = Integer.parseInt(digits.substring(0,1));
            if(map.containsKey(digit)){
                if(ans.size()==0){
                    for(String s : map.get(digit)){
                        ans.add(s.toLowerCase());
                    }
                }else{
                    List<String> newD =map.get(digit);
                    ArrayList<String> newLIst = new ArrayList<>();
                    for(String s: ans){
                        for(String t:newD){
                            newLIst.add(s.concat(t.toLowerCase()));
                        }
                    }
                    ans.clear();
                    ans = newLIst;
                }
            }
            digits = digits.substring(1,digits.length());

        }
        return ans;
    }
}
