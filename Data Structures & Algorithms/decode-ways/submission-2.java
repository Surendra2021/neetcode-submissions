class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        if(n==0 || s.charAt(0)=='0'){
            return 0;
        }

        int[] dp = new int[n+1];
        dp[0]=1;
        dp[1]=1;

        for(int i=1;i<n;i++){
            if(s.charAt(i)!='0'){
                dp[i+1]= dp[i+1]+dp[i];
            }

            int temp = Integer.parseInt(s.substring(i-1,i+1));
            if(temp>=10 && temp<=26){
                dp[i+1]=dp[i+1]+dp[i-1];
            }
        }
        return dp[n];
    }
}
