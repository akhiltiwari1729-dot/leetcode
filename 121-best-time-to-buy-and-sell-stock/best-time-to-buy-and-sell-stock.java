class Solution {
    public int maxProfit(int[] prices) {
        int min=prices[0];
        int max=0;
       
        for(int j=0;j<prices.length;j++){
            if(prices[j]<min){
                min=prices[j];
            }
            int diff=prices[j]-min;
         max=Math.max(max,diff);
           
            }

        
        return max;
    }
}