class Solution {
    public int characterReplacement(String s, int k) {
        int left=0;
        int right = 0;
        int maxLen=0;
        HashMap<Character,Integer> map = new HashMap<>();
        //AAABABBAA
        while(right<s.length()){
            map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
            int mostFreq = Collections.max(map.values());
            int windowLen = right-left+1;
            //A A A B A B B A A
            /**we know that if windowLen =5 (A A A B A) and mostFreq = A=4 
            if k=2 we still know that it can cover that B still so maxLen = windowLen
            if k=1 same
            if k=0 then windowLen-mostFreq = 5-4 =1 <=K=0? no 5<=0 so means we cannot 
            take this window we need to shrink the windows until it becomes valid again
            
            **/
            if(windowLen-mostFreq<=k){
                maxLen = Math.max(windowLen,maxLen);
            }else{
                map.put(s.charAt(left),map.get(s.charAt(left))-1);
                left++;
            }
            right++;

        }  
        return maxLen; 
    }
}
