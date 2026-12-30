class Solution {
    public int buyChoco(int[] prices, int money) {
        int ans=-1;
        int n=prices.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(prices[i]+prices[j]<=money){
                    int lo=money-prices[i]-prices[j];
                    ans=Math.max(ans,lo);
                }
            }
        }
        return ans==-1?money:ans;
    }
}