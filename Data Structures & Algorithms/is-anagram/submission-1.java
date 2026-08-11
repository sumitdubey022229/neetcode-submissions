class Solution {
    public boolean isAnagram(String s, String t) {
        if(s==null||t==null)
            return s!=null&&t!=null;

        if(s.length()!=t.length())
            return false;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<s.length();i++){
            int ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(int i=0;i<s.length();i++){
            int ch = t.charAt(i);
            if(!map.containsKey(ch))
                return false;
            int count = map.get(ch)-1;
            map.remove(ch);
            if(count!=0)
                map.put(ch,count);
        }
        return map.size()==0;
    }
}
