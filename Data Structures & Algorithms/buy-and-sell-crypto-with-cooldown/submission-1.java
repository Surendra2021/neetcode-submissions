class Solution {
    public int maxProfit(int[] prices) {
        int[][] dp = new int[prices.length][2];
        for(int i=0;i<prices.length;i++){
            dp[i][0]=-1;
            dp[i][1]=-1;
        }
        return dp(prices,0,1,dp);
    }

    public int dp(int[] prices,int index,int buy,int[][] dp){
        if(index>=prices.length){
                return 0;
        }
        if(dp[index][buy]!=-1)return dp[index][buy];
        int profit;
        if(buy ==1){
            profit = Math.max(-prices[index] + dp(prices,index+1,0,dp),dp(prices,index+1,1,dp));
        } else {
            profit = Math.max(prices[index] + dp(prices,index+2,1,dp),dp(prices,index+1,0,dp));
        }
        dp[index][buy]=profit;
        return profit;
    }
}
