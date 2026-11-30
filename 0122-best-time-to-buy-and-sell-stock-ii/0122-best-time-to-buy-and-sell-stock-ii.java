class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int maxx=0;
        for(int i=1;i<n;i++){
            if(prices[i]>prices[i-1]){
                maxx+=prices[i]-prices[i-1];
            }
        }
        return maxx;
    }
}