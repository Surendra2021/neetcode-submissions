class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        for(int i=0;i<dp.length;i++){
            dp[i]=amount+1;
        }
        dp[0]=0;
        for(int i=1;i<dp.length;i++){
            for(int coin:coins){
                if(coin<=i){
                    int amountleft = dp[i-coin];
                    int total = amountleft + 1;
                    dp[i]=Math.min(dp[i],total);
                }
            }
        }
        if(dp[amount]==amount+1)return -1;
        return dp[amount];
    }
}
