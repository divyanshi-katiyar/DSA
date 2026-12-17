class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int profit=0;
        int maxprofit=0;
        int minprice=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            profit=prices[i]-minprice;
            maxprofit=Math.max(profit,maxprofit);
            minprice=Math.min(prices[i],minprice);
        }
        return maxprofit;
    }
}