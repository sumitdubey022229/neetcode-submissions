class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<Integer>();
        int[] res = new int[temperatures.length];
        for(int i=0;i<temperatures.length;i++){
            if(!stack.isEmpty()){
                while(!stack.isEmpty()&&temperatures[stack.peek()]<temperatures[i]){
                    int idx = stack.pop();
                    res[idx] = i-idx;
                }
                stack.push(i);
            }else{
                stack.push(i);
            }
        }
        return res;
    }
}
