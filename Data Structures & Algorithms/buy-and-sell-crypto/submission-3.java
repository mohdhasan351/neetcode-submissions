class Solution {
    public int maxProfit(int[] prices) {
        //10,1,5,6,7,1
        int start=0; //buying
        int end = start+1; //selling
        int profit=0;
        while(end<prices.length){
            //buying at higher selling at lower
            if(prices[start]>prices[end]){
                start=end;
            }else{
                profit=Math.max(prices[end]-prices[start],profit);
            }

            end++;
        }
        return profit;
    }
}
