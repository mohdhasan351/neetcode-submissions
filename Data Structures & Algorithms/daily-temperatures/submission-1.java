class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> stack = new ArrayDeque<>();
        int [] output = new int[temperatures.length];
        for(int i=0;i<temperatures.length;i++){
            int incomingTemp = temperatures[i];
            //stack should not be empty and top of stack should be less than incomingTemp
            while(!stack.isEmpty() && temperatures[stack.peek()]<incomingTemp){
                int indexAtTop = stack.pop();
                output[indexAtTop] = i-indexAtTop;
            }

            stack.push(i);
        }

        return output;
    }
}
