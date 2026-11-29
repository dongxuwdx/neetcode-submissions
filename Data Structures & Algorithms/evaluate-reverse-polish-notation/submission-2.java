class Solution {
    
    Stack<Integer> stack;
    
    public int evalRPN(String[] tokens) {
        stack = new Stack<>();

        for(String str : tokens){
            if(str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/")){
                int num1 = stack.pop();
                int num2 = stack.pop();
                if(str.equals("+")){
                    stack.push(num1 + num2);
                }else if(str.equals("-")){
                    stack.push(num2 - num1);
                }else if(str.equals("*")){
                    stack.push(num1 * num2);
                }else if(str.equals("/")){
                    stack.push(num2 / num1);
                }
            }else{
                int num = Integer.valueOf(str);
                stack.push(num);
            }
        }

        return stack.peek();
    }
}
