class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        int result = 0;
        for(String str : tokens){
            // beacuse it can be "12" 12 whistr can contain both digit so better to streck for operators
           
            boolean isOperator = str.equals("-") || str.equals("+")
                  || str.equals("/") || str.equals("*");
           
            if(!isOperator){
                stack.push(Integer.parseInt(str));
            }else{
                    int rightOperand = stack.pop();
                    int leftOperand = stack.pop();
                    if(str.equals("+"))result = leftOperand+rightOperand;
                    else if(str.equals("-"))result = leftOperand-rightOperand;
                    else if(str.equals("/"))result = leftOperand/rightOperand;
                    else if(str.equals("*")) result = leftOperand*rightOperand;

                   
                    //System.out.println(leftOperand+ " "+str+" "+rightOperand);
                    //System.out.println(result);

                    stack.push(result);

            }
        }
        /**

Think about whether the stack can ever be empty after evaluating a valid RPN expression.

Every operator consumes two operands and produces one result. Therefore, a valid expression always leaves exactly one element in the stack.

        **/
        return stack.pop();
    }
}
