class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b)->Integer.compare(b,a));
        int noOfIterations = nums.length-k+1;
        int [] results = new int [noOfIterations];
        for(int i=0;i<k;i++){
            maxHeap.offer(nums[i]);
        }
        results[0]=maxHeap.peek();
        int left=1;
        int right = k;
        while(right<nums.length){
            maxHeap.remove(nums[left-1]);
            maxHeap.offer(nums[right]);
            results[left]=maxHeap.peek();
            left++;
            right++;
        }

        return results;

    }
}
