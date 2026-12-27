class Solution {
    public String longestPalindrome(String s) {
        int maxLength =0;
        String finalpalindrome = "";

        for(int i=0;i<s.length();i++){
            String palindrome = isPal(s,i,i);
            maxLength = Math.max(palindrome.length(),finalpalindrome.length());

            if(palindrome.length()==maxLength){
                finalpalindrome = palindrome;
            }

            if(i+1<s.length() && s.charAt(i)==s.charAt(i+1)){
                palindrome = isPal(s,i,i+1);
                maxLength = Math.max(palindrome.length(),finalpalindrome.length());

                if(palindrome.length()==maxLength){
                    finalpalindrome = palindrome;
                }
            }
            
        }
        return finalpalindrome;
    }




    public String isPal(String s, int left,int right){
        while(left>0 && right<s.length()-1 && s.charAt(left-1)==s.charAt(right+1)){
            left--;
            right++;
        }
        return s.substring(left,right+1);
    }
}
