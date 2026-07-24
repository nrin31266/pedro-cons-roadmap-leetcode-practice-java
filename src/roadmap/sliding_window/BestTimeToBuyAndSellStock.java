package roadmap.sliding_window;

public class BestTimeToBuyAndSellStock {
    static class Solution {
        public int maxProfit(int[] prices) {
            int buy = prices[0];
            int maxProfit = 0;

            for(int i = 1; i< prices.length; i++){
                int current = prices[i];
                if(current < buy){
                    buy =current;
                }
                maxProfit = Math.max(maxProfit, current - buy);
            }


            return maxProfit;
        }


    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.maxProfit(new  int[]{7,1,5,3,6,4}));
    }
}
