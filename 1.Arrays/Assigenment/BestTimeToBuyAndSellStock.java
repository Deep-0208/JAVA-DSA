public class BestTimeToBuyAndSellStock {
    public static int getMaxProfit(int prices[]) {
        int buyPrice = Integer.MAX_VALUE; //minPrice
        int maxProfit = 0;

        for(int i=0 ; i<prices.length ; i++){
            if(prices[i] < buyPrice){
                buyPrice = prices[i];
            }else{
                int profit = prices[i] - buyPrice;
                maxProfit = Math.max(profit, maxProfit);
            }
        }
        return maxProfit;
    }
    public static void main(String[] args) {
        int prices[] = {7, 6, 4,  3, 1};
        System.out.println(getMaxProfit(prices));
    }
}
