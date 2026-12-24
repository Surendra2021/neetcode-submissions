class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        backtrack(s,0,result,new ArrayList<>());
        return result;
    }

    public void backtrack(String s, int index, List<List<String>> result,List<String> current){

        if(s.length() == index){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i=index;i<s.length();i++){

            if(isPalindrome(s,index,i)==false){
                continue;
            }
            current.add(s.substring(index,i+1));
            backtrack(s,i+1,result,current);
            current.remove(current.size()-1);
        }
    }

    public boolean isPalindrome(String s, int left,int right){
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
