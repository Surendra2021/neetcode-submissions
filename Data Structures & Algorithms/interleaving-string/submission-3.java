class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int row = s1.length();
        int col = s2.length();
        
        if((row+col)!=s3.length())return false;
        boolean[][] dp = new boolean[row+1][col+1];
        dp[0][0]=true;
        for(int i=0;i<=row;i++){
            for(int j=0;j<=col;j++){
                if(i==0 && j==0){
                    continue;
                }
                char need = s3.charAt(i+j-1);
                if(i>0 && dp[i-1][j]==true && s1.charAt(i-1)==need){
                    dp[i][j]=true;
                }
                if(j>0 && dp[i][j-1]==true && s2.charAt(j-1)==need){
                    dp[i][j]=true;
                }
            }
        }
        return dp[row][col];
    }
}
