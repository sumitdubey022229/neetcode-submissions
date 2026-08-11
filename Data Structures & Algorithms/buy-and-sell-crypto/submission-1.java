class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int start=0,end=start+1;
        for(int i=start+1;end<prices.length&&start<prices.length;){
            int max = prices[end]-prices[start];
            System.out.println("start - "+start+"  end - "+end +"  max - "+max);
            if(prices[end]>prices[start]){
                end++;
            }else{
                start++;
                if(start==end)
                    end++;
            }
            maxProfit = Math.max(max,maxProfit);
        }
        return maxProfit;
    }
}
