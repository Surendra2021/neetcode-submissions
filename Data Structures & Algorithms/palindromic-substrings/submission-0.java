class Solution {
    public int countSubstrings(String s) {
        int count=0;

        for(int i=0;i<s.length();i++){
            count = count + isPal(s,i,i);
          

            if(i+1<s.length() && s.charAt(i)==s.charAt(i+1)){
                count = count + isPal(s,i,i+1);
            }
            
        }
        return count;
    }




    public int isPal(String s, int left,int right){
        int count =1;
        while(left>0 && right<s.length()-1 && s.charAt(left-1)==s.charAt(right+1)){
            left--;
            right++;
            count++;
        }
        return count;
    }
}

