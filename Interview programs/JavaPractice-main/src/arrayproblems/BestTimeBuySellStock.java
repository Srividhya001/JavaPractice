package arrayproblems;

import java.util.ArrayList;
//import java.util.Collections;
import java.util.List;

public class BestTimeBuySellStock {
    public static void main(String[] args){
        int[] prices={7,6,4,3,1};

      /*you are given an array prices where prices[i] is the price of a given stock on the ith day.

                You want to maximize your profit by choosing a single day to buy one stock and
                 choosing a different day in the future to sell that stock.lEETCODE 121
       */

       int[] pricesArr={7,2,4,5,1,3,6,4};

       int buy_price=pricesArr[0];
       int max_profit=0;

       int current_profit;
       /***
        * At each day:
        *
        * Update minimum buying price so far
        *
        * Calculate profit if sold today
        *
        * Update max profit**/

       for(int i=1;i< pricesArr.length;i++){
           if(pricesArr[i]< buy_price) {
               buy_price = pricesArr[i];
           }
           current_profit=pricesArr[i]-buy_price;
               if(current_profit>max_profit)
               {
                   max_profit=current_profit;
               }
       }

       System.out.println("max from 2nd" + max_profit);
 }
}
