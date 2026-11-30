class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = prices [0];
        int maxProfit = 0;
        for (int i=1;i< prices.length;i++){
            minPrice = Math.min(minPrice, prices[i]);
            maxProfit = Math.max(maxProfit, prices[i]-minPrice);
        }
        return maxProfit;
    }
}
// min = 10 , max = 0
// min = 8 , max = 0
// min = 7,  max = 0
// 5, 6 
