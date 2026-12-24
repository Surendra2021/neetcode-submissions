class Solution {
    String[] keypad = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if(digits.isEmpty()){
            return result;
        }
        backtrack(digits,0,new ArrayList<>(),result);
        return result;
        
    }

    public void backtrack(String digits, int index, List<String> current, List<String> result){

        if(index == digits.length()){
            result.add(String.join("",current));
            return;
        }

        int digit = digits.charAt(index)-'0';
        String letters = keypad[digit];

        for(int i=0;i<letters.length();i++){
            current.add(String.valueOf(letters.charAt(i)));
            backtrack(digits,index+1,current,result);
            current.remove(current.size()-1);
        }
    }
}
