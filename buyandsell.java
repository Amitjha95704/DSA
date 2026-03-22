

// public class buyandsell {
//     public static int buyAndselL(int prices[]){
//         int bp = Integer.MAX_VALUE;
//         int maxp = 0;
//         for(int i=0; i<prices.length; i++){
//             if(bp < prices[i]){
//                 int profit = prices[i] - bp;
//                 maxp = Math.max(maxp, profit);

//             } else {
//                 bp = prices[i];
//             }
    

//         }
//       return maxp;

//     }
//     public static void main(String[] args) {
//         // int prices[] = {7,1,3,3,6,4};
//         // int prices[] = {7,1,5,3,6,4};
//         // int prices[] = {7,6,4,3,1};
//         int prices[] = {100, 180, 260,  
//             310, 40, 535, 695};
//         System.out.println(buyAndselL(prices));
        
//     }
// }


class GFG 
{ 
    // Function to calculate the maximum profit
	static int maxProfit(int prices[], int size) 
	{	 
		int maxProfit = 0; // Initialize profit variable
	
		// Start the loop from the second day, comparing it with the previous day
		for (int i = 1; i < size; i++) {
		    // If the current day's price is higher than the previous day's price
			if (prices[i] > prices[i - 1]) {
			    // Add the difference to the total profit
				maxProfit += prices[i] - prices[i - 1]; 
			}
		}
		return maxProfit; // Return the accumulated profit
	} 

	// Driver code 
	public static void main(String[] args) 
	{	 
		// Example stock prices over consecutive days
		int price[] = {100, 180, 260, 310, 40, 535, 695}; 
		int n = price.length; 

		// Function call to calculate max profit and print it
		System.out.println(maxProfit(price, n)); 
	} 
} 