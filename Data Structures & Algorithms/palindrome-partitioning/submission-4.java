class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> current = new ArrayList<>();
        backtrack(s,0,new ArrayList<>(),result);
        return result;
    }

    public void backtrack(String s, int index,List<String> current, List<List<String>> result){

        if(s.length()==index){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i=index;i<s.length();i++){
            if(isPalindrom(s,index,i)==false){
                continue;
            }
            current.add(s.substring(index,i+1));
            backtrack(s,i+1,current,result);
            current.remove(current.size()-1);
        }
    }

    public boolean isPalindrom(String s, int left,int right){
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
