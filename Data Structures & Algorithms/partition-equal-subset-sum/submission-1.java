class Solution {
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int n:nums){
            sum = sum+n;
        }

        if(sum%2!=0)return false;
        int target = sum/2;
        return part(nums,target);
    }

    public boolean part(int[] nums,int target){

        boolean[] dp = new boolean[target+1];
        dp[0]=true;
        for(int n:nums){
            for(int t = target;t>=n;t--){
                if(dp[t-n]==true){
                    dp[t]=true;
                }
            }
        }
        return dp[target];
    }
}
