class Solution {
    public boolean isValid(String s) {
        //there are only 3 types of parentheses
        //mapping each with its corresponding closing parantheses
        HashMap<Character,Character> map = new HashMap<>();
        map.put('}','{'); //closing is the key because when we get closing we will check does it 
        //matches the top of the stack opening parenthesis
        map.put(']','[');
        map.put(')','(');

        Deque<Character> stack = new ArrayDeque<>(); //only use for opening tags 
        for(char ch : s.toCharArray()){
            if(!map.containsKey(ch))//when map is not containing key means it is opening paran..
                stack.push(ch);
            else{
                //means it is now a closing paranethesis in ch
                //ch is closing and top is opening so match top with ch value (opening)
                if(stack.isEmpty() || stack.peek()!=map.get(ch))  
                    return false;
                stack.pop();
            }
            System.out.println(stack);
            
        }
        //when there is no closing paranthesis then else won't run so we need to check if stack is not empty then it means we will return false
        return stack.isEmpty()?true:false;
        
    }
}
