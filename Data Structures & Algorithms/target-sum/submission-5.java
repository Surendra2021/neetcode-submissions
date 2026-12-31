class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        
        
        int total=0;
        for(int i=0;i<nums.length;i++){
                total = total+nums[i];
        }
        if(target>total || target<-total)return 0;
        int sub = (total-target);
        if(sub%2!=0)return 0;
        sub = sub/2;
        int[][] dp = new int[nums.length][sub+1];
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                dp[i][j]=-1;
            }
        }
        return dp(nums,sub,nums.length-1,dp);
    }

    public int dp(int[] nums,int sub,int index,int[][] dp){

        if(index < 0){
            if(sub==0)return 1;
            return 0;
        }
        if(dp[index][sub]!=-1)return dp[index][sub];

        int nottake = dp(nums,sub,index-1,dp);
        int take =0;
        if(nums[index]<=sub){
            take = dp(nums,sub-nums[index],index-1,dp);
        }

        dp[index][sub]=take+nottake;
        return dp[index][sub];
    }
}
