class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int minprice=Integer.MAX_VALUE;
        int maxprofit=0;
        for(int i=0;i<n;i++){
            if(prices[i]<=minprice){
                minprice=prices[i];
            }
            else{
            int profit=prices[i]-minprice;
            maxprofit=Math.max(profit,maxprofit);
        }
        }
        return maxprofit;
    }
}