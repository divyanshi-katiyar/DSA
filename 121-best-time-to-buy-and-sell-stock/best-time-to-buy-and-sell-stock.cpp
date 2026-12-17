class Solution {
public:
    int maxProfit(vector<int>& prices) {
        int n=prices.size();
        int profit=0;
        int maxprofit=0;
        int minprice=INT_MAX;
        for(int i=0;i<n;i++){
            profit=prices[i]-minprice;
            maxprofit=max(profit,maxprofit);
            minprice=min(prices[i],minprice);
        }
        return maxprofit;
    }
};