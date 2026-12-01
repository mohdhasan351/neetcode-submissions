class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        int right =0;
        int maxLen=0;
        HashSet<Character> hset = new HashSet<>();
        //C D A D B
        while(right<s.length()){
            // we found the duplicate while traversing so we shrink the window from left
            while(hset.contains(s.charAt(right))){
                hset.remove(s.charAt(left));
                left++;
            }
            //now window is valid 
            hset.add(s.charAt(right));
            maxLen = Math.max(maxLen,right-left+1);
            right++;

        }
        return maxLen;
    }
}
