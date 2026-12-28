class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] dp = new boolean[s.length()+1];
        dp[0]=true;

        for(int start = 1;start<=s.length();start++){
            for(int end=0;end<start;end++){
                if(dp[end]==true && wordDict.contains(s.substring(end,start))){
                    dp[start]=true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }
}
