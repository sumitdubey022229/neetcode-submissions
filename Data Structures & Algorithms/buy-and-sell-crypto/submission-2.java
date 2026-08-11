class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int start=0,end=start+1;
        for(int i=start+1;end<prices.length&&start<prices.length;){
            int max = prices[end]-prices[start];
            if(prices[end]>prices[start]){
                maxProfit = Math.max(max,maxProfit);
            }else{
               start = end;
            }
            end++;
        }
        return maxProfit;
    }
}
