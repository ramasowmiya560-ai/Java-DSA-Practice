// package BuyStock;

public class BuySell
{

    

        public static int buySell(int[] arr)
        {
            int buy = Integer.MAX_VALUE;
            
            int profit = 0;
            for(int i : arr)
            {
                if(i < buy )
                {
                    buy = i;
                }else if(i-buy > profit)
                {
                    profit =Math.max(profit, i-buy);
                }
                

            }
            return profit;

        }
    
    public static void main(String[] args)
    {
        int[] arr = {  7, 1, 3, 5, 6, 2};

        System.out.println(buySell(arr));
    }
    
}
