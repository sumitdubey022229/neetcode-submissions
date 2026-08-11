class Solution {
    public boolean isValid(String s) {
        HashMap<String,String> map = new HashMap<>();
        map.put("(",")");
        map.put("{","}");
        map.put("[","]");

        Stack<String> stack = new Stack<>();

        for(int i=0;i<s.length();i++){
            System.out.println(stack);
            String ch = s.substring(i,i+1);
            if(!stack.isEmpty()){
                if(map.containsKey(ch)){
                    stack.push(ch);
                }else{
                    if(!ch.equals(map.get(stack.peek()))){
                        return false;
                    }else{
                        stack.pop();
                    }
                }
            }else{
                stack.push(ch);
            }
            System.out.println(stack);

        }

        return stack.isEmpty();

    }
}
