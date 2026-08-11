class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i)))
                sb.append(s.charAt(i));
        }
        s = sb.toString();
        int  n= s.length();
        int start=0,end=n-1;
        while(start<=end){
            if(start>=s.length()||end<0){
                if(start>=s.length()&&end<0)
                    return true;
                else
                    return false;
            }
            System.out.println("start - "+start + "  char "+s.charAt(start));
            System.out.println("start - "+end + "  char "+s.charAt(end));
            if(s.charAt(start)!=s.charAt(end))
                return false;
            else{
                start++;end--;
            }
            
        }

        return true;
    }
}
