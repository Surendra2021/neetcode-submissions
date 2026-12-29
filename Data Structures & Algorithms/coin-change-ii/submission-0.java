class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][amount+1];
        for(int i=0;i<coins.length;i++){
            for(int j=0;j<amount+1;j++){
                dp[i][j]=-1;
            }
        }
        return dp(coins,amount,dp,coins.length-1);
    }

    public int dp(int[] coins,int amount,int[][] dp,int index){
        if(index==0){
            if(amount%coins[index]==0)return 1;
            return 0;
        }
        if(dp[index][amount]!=-1)return dp[index][amount];
        int nottake = dp(coins,amount,dp,index-1);
        int take=0;
        if(coins[index]<=amount){
             take = dp(coins,amount-coins[index],dp,index);
        }

        dp[index][amount]=nottake+take;
        return dp[index][amount];
    }
}
