class Solution {
    public List<String> generateParenthesis(int n) {
        Set<String> allParenthesis = new HashSet<String>();

        helper(0,n,n,n,new String(),allParenthesis);
        return new ArrayList<String>(allParenthesis);
    }

    public static void helper(int curr,int open,int close,int n,String par, Set<String> res){
        
        if(curr<0||par.length()>2*n||open<0||close<0||curr>n){
            return;
        }
        if(par.length()==2*n&&curr==0){
            res.add(par);
        }
        

        helper(curr+1,open-1,close,n,par.concat("("),res);
        helper(curr-1,open,close-1,n,par.concat(")"),res);
    }
}
