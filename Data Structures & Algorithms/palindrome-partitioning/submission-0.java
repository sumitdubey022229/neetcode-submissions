class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        findPalindromes(s,new ArrayList<String>(),res);
        return res;
    }

    public void findPalindromes(String s,List<String> curr, List<List<String>> result){
        if(s.length()==0){
            result.add(new ArrayList<String>(curr));
            return;
        }
        
        
        for(int i=0;i<s.length();i++){
            String sub = s.substring(0,i+1);
            String remaining = (i==s.length()-1)?"":s.substring(i+1,s.length());

            if(checkPalindrome(sub)){
                curr.add(sub);
                findPalindromes(remaining,curr,result);
                curr.remove(curr.size()-1);
            }
        }
    }

    public boolean checkPalindrome(String s){
        if(s.length()<=1)
            return true;
        
        if(s.charAt(0)==s.charAt(s.length()-1))
            return checkPalindrome(s.substring(1,s.length()-1));
        return false;
    }
}