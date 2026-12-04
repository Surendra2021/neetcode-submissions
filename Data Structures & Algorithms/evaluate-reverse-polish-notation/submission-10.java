class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        int result = 0;
        int a=0;
        int b =0;
        for (String token : tokens) {
            if (token.matches(".*\\d.*")) {
                stack.push(Integer.parseInt(token));
            } else {
                if(token.equals("+")){
                    a = stack.pop(); 
                    b = stack.pop();
                    result = a+b;
                } else if(token.equals("*")){
                    a = stack.pop(); 
                    b = stack.pop();
                    result = a*b;
                } else if(token.equals("-")){
                    a = stack.pop(); 
                    b = stack.pop();
                    result = b-a;
                } else if(token.equals("/")){
                    a = stack.pop(); 
                    b = stack.pop();
                    result = b/a;
                    
                   
                }
                stack.push(result);
            }
        }
        return stack.pop();
    }
}
