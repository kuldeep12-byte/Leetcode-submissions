class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit=0;
        int mini=Integer.MAX_VALUE;
        for(int i=0; i<prices.length;i++){
            if(prices[i]<mini){
                mini=prices[i];
                }else if(prices[i]-mini>maxProfit){
                    maxProfit=prices[i]-mini;

                }
            
        }return maxProfit;
        
    }
}