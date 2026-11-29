class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> resultList = new ArrayList<>();
        for(int i=0;i<nums.length-2;i++){
            
            int start = i+1;
            int end = nums.length-1;
            while(start<end){
                int s=nums[start];
                int e=nums[end];
                int f=nums[i];
                if(f+s+e==0){
                    resultList.add(Arrays.asList(f,s,e));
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
        resultList =new ArrayList(new HashSet(resultList));
        return resultList;
    }
}
