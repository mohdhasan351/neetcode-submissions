class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> hset = new HashSet<>();
        int left=0;
        int right=0;
        int maxLen =0;
        //A B C A A B C
        while(right<s.length()){

            //when we found duplicate then we shrink the window until it becomes valid
            while(hset.contains(s.charAt(right))){
                hset.remove(s.charAt(left));
                left++;
            }
            //now window is valid
            hset.add(s.charAt(right));
            maxLen = Math.max(right-left+1,maxLen);
            right++;

        }
        return maxLen;
    }
}
