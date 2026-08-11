class Solution {
    public String longestPalindrome(String s) {
        int maxLength = 0;
        String max="";

        for(int i=0;i<s.length();i++){
            StringBuilder sb = new StringBuilder();
            sb.append(s.charAt(i));
            String s1 = findLS(s,i,i,sb);
            sb = new StringBuilder();
            if(i<s.length()-1&&s.charAt(i)==s.charAt(i+1)){
                sb.append(s.charAt(i));
                sb.append(s.charAt(i+1));
                String s2 = findLS(s,i,i+1,sb);
                if(s2.length()>s1.length()){
                    s1 = s2;
                }
            }
            if(s1.length()>maxLength){
                maxLength = s1.length();
                max = s1;
            }

        }
        return max;
    }

    public String findLS(String s,int sIndex, int eIndex,StringBuilder curr){
        if(sIndex<=0||sIndex>=s.length()-1||eIndex<=0||eIndex>=s.length()-1){
            return curr.toString();
        }

        if(s.charAt(sIndex-1)==s.charAt(eIndex+1)){
            curr.insert(0,s.charAt(sIndex-1));
            curr.append(s.charAt(eIndex+1));
            return findLS(s,sIndex-1,eIndex+1,curr);
        }
        return curr.toString();
    }
}
