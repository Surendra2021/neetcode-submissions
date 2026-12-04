class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        char[] c = s.toCharArray();
        int maxCount =0;
        int count=0;
        int left=0;
        for(int i =0;i<c.length;i++){
                while(set.contains(c[i])){
                    set.remove(c[left]);
                    left++;
                } 
                set.add(c[i]);
            maxCount = Math.max(maxCount,i-left+1);
        }
        return maxCount;
    }
}
