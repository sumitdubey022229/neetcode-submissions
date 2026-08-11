class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        Set<String> operators = new HashSet<>();
        Collections.addAll(operators,new String[]{"+","-","*","/"});

        for(int i=0;i<tokens.length;i++){
            if(operators.contains(tokens[i])){
                if(!stack.isEmpty()){
                    int x = stack.pop();
                    int y = stack.pop();
                    switch(tokens[i]){
                        case "+": 
                            stack.push(x+y);
                            break;
                        case "-": 
                            stack.push(y-x);
                            break;
                        case "*": 
                            stack.push(x*y);
                            break;
                        case "/": 
                            stack.push(y/x);
                            break;
                    }
                }else{
                    return -1;
                }
            }else{
                stack.push(Integer.parseInt(tokens[i]));
            }
        }
        return stack.pop();
    }
}
