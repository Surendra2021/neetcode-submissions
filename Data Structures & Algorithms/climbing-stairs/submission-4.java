class Solution {
    
    public int climbStairs(int n) {
        int[] mem = new int[n+1];
        return dp(n,mem);
        
    }

    public int dp(int n, int[] mem){
        if(n==0) return 1;
        if(n==1) return 1;
        if(mem[n]!=0) return mem[n];
        int takeone = dp(n-1,mem);
        int taketwo = dp(n-2,mem);
        mem[n] = takeone+taketwo;
        return mem[n];
    }
}
