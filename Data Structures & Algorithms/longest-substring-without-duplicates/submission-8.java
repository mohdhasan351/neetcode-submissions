class Solution {
    //O(n^2)
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> hset = new HashSet<>();
        char []ch = s.toCharArray();
        int maxLen=0;

        for(int i=0;i<ch.length;i++){
            if(!hset.add(ch[i])){
                continue;
            }
            maxLen = Math.max(maxLen,hset.size());
            for(int j=i+1;j<ch.length;j++){
                if(!hset.contains(ch[j])){
                    hset.add(ch[j]);
                    maxLen = Math.max(maxLen,hset.size());
                }else{
                    hset.remove(ch[j]);
                    break;
                }
            }
            hset.clear();
        }
        return maxLen;
    }
}
