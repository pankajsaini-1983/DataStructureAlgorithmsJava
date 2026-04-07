public class BestTimeToBuySellStock {
    public int maxProfit(int[] prices) {
        if (prices.length < 2) {
            return 0; // Need at least 2 days to buy and sell
        }
        
        int minPrice = Integer.MAX_VALUE; // Start with a very high price
        int maxProfit = 0;
        
        for (int price : prices) {
            // Update minimum price seen so far
            if (price < minPrice) {
                minPrice = price;
            }
            
            // Calculate potential profit if we sold today
            int potentialProfit = price - minPrice;
            
            // Update maximum profit if this is better
            if (potentialProfit > maxProfit) {
                maxProfit = potentialProfit;
            }
        }
        
        return maxProfit;
    }
    
    // Example usage
    public static void main(String[] args) {
        // BestTimeToBuySellStock solution = new BestTimeToBuySellStock();
        // int[] prices = {7, 2, 5, 1, 2, 2,2,1};
        int[] prices = {7, 2, 5, 6, 4,10,7, 1};
        // int profit = solution.maxProfit(prices);
        
        // System.out.println("Maximum profit: $" + profit);
        
        // Let's trace through it
        System.out.println("\nDay-by-day calculation:");
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        
        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
                System.out.println("Day " + (i+1) + ": New minimum price = $" + minPrice);
            }
            
            int potentialProfit = prices[i] - minPrice;
            if (potentialProfit > maxProfit) {
                maxProfit = potentialProfit;
                System.out.println("Day " + (i+1) + ": New maximum profit = $" + maxProfit + 
                                 " (buy at $" + minPrice + ", sell at $" + prices[i] + ")");
            }
        }
    }
}
// int[] prices = { 7, 2, 5, 6, 4, 10, 7, 1, 7, 2, 5, 6, 4 };
// int maxPrice = 0, minPrice = Integer.MAX_VALUE, maxProfit = 0, currentProfit = 0;
// for (int i = 0; i < prices.length; i++) {
// maxPrice = prices[i];
// if (prices[i] < minPrice) {
//     minPrice = prices[i];
// }
// currentProfit = prices[i] - minPrice;
// if (currentProfit > maxProfit) {
//     maxProfit = currentProfit;
//     System.out.println("maxProfit: " + maxProfit + " minPrice: " + minPrice + " maxPrice:" + maxPrice);
// }
// }
