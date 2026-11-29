class Solution {

    Stack<Num> stack;

    public int[] dailyTemperatures(int[] temperatures) {
        stack = new Stack<>();
        int[] result = new int[temperatures.length];
        for(int i = 0;i<temperatures.length;i++){
            Num n = new Num(temperatures[i], i);
            if(stack.isEmpty()){
                stack.push(n);
            }else{
                while(!stack.isEmpty()&&temperatures[i]>stack.peek().val){
                    Num currentNum = stack.pop();
                    result[currentNum.index] = i - currentNum.index;
                }
                stack.push(n);
            }
        }
        return result;
    }

    class Num{
        int val;
        int index;
        Num(int val, int index){
            this.val = val;
            this.index = index;
        }
    }
}
