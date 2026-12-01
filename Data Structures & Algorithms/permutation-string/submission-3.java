class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length() || s1.length()==0) return false;
        if(s1.equals(s2)) return true;
        char [] chs1 = new char [26];
        char [] chs2 = new char [26];
        for(int i=0;i<s1.length();i++){
            chs1[s1.charAt(i)-'a']++;
            chs2[s2.charAt(i)-'a']++;
        }
        if(Arrays.equals(chs1,chs2)) return true;
        int left =0;
        int right =s1.length();
        while(right<s2.length()){
            chs2[s2.charAt(right)-'a']++;
            chs2[s2.charAt(left)-'a']--;
            right++;
            left++;
        if(Arrays.equals(chs1,chs2)) return true;    

        } 
        return false;
    }
}
