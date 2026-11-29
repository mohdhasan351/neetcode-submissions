class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> resultList = new ArrayList<>();
        for(int i=0;i<nums.length-2;i++){
            //skiping duplicate numbers 
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }


            int start = i+1;
            int end = nums.length-1;
            while(start<end){
                int s=nums[start];
                int e=nums[end];
                int f=nums[i];
                if(f+s+e==0){
                    resultList.add(Arrays.asList(f,s,e));

                    //skip same values as result that we just added 
                    while(start<end && nums[start+1]==s)start++;
                    while(start<end && nums[end-1]==e) end--;

                    start++;
                    end--;
                }else{
                    if(f+s+e<0){
                        start++;
                    }else{
                        end--;
                    }
                }
            }

        }
        //resultList =new ArrayList(new HashSet(resultList));
        return resultList;
    }
}
