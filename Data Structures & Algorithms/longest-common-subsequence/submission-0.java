class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] mem = new int[text1.length()+1][text2.length()+1];

        return dp(text1,text2,text1.length()-1,text2.length()-1,mem);
    }

    public int dp(String text1,String text2,int m,int n,int[][] mem){
        if(m<0||n<0)return 0;
        if(mem[m][n]!=0)return mem[m][n];
        if(text1.charAt(m)==text2.charAt(n)){
            mem[m][n]= 1+ dp(text1,text2,m-1,n-1,mem);
        } else {
            mem[m][n]=Math.max(dp(text1,text2,m-1,n,mem),dp(text1,text2,m,n-1,mem));
        }
        return mem[m][n];
    }
}
