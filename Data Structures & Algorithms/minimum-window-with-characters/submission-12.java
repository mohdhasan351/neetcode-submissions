class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> tmap = new HashMap<>();
        //freq of each char in t
        for(int i=0;i<t.length();i++){
            tmap.put(t.charAt(i),tmap.getOrDefault(t.charAt(i),0)+1);
        }
        HashMap<Character,Integer> smap = new HashMap<>();
        int left =0;
        int right = 0;
        String minString ="";
        int minLen = Integer.MAX_VALUE;
        int start =0;
        int end =0;

        /**
        s="OUZODYXAZV"
        t="XYZ"
        **/
        while(right<s.length()){
            if(tmap.containsKey(s.charAt(right))){
                smap.put(s.charAt(right),smap.getOrDefault(s.charAt(right),0)+1);
            }
            while(isValid(smap,tmap)){
                
                if(minLen>right-left+1){
                    minLen=right-left+1;
                    start = left;
                    end = right;
                   // minString = s.substring(left,right+1);// create brand new array and copy all of it so not optimized
                }
                if(tmap.containsKey(s.charAt(left))){
                    smap.put(s.charAt(left),smap.getOrDefault(s.charAt(left),0)-1);
                }
                left++;
            }
            right++;
        }
        minString = s.substring(start,end+1);
        //when no valid window found then minLen is at max value  no updation
        return minLen==Integer.MAX_VALUE?"":minString;


    }

    private boolean isValid(HashMap<Character,Integer> smap,HashMap<Character,Integer> tmap){
        for(char tkey : tmap.keySet()){ //returns keys of tmap
            if(smap.getOrDefault(tkey,0)<tmap.get(tkey)){ 
                return false; // means that char is not present or present but freq of it is more in tmap 
            }
        }
        return true;
    }
}
