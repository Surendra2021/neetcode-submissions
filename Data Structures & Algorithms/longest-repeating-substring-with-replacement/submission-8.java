class Solution {
    public int characterReplacement(String s, int k) {
        HashSet<Character> set = new HashSet<>();
        char[] c = s.toCharArray();
        int[] arr = new int[26];
        int left=0;
        int maxCount=0;
        int maxLength=0;
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'A']++;
            maxCount = Math.max(maxCount,arr[s.charAt(i)-'A']);
            if(((i-left+1)-maxCount)>k){
                arr[s.charAt(left)-'A']--;
                left++;
            }
            maxLength = Math.max(maxLength,i-left+1);
        }
        return maxLength;

    }
}
