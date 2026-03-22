// public class subarrays {
//     public static void printSubarrays(int[] numbers) {
//         int ts = 0;
    
//     for(int i=0; i<numbers.length; i++){
//         int start = i;
//         for(int j=i; j<numbers.length; j++){
//             int end = j;
//             for(int k=start; k<=end; k++){
//                 System.out.print(numbers[k]+" ");
              

//             }
//             ts++;
//             System.out.println();

//         }
//         System.out.println();
//     }
//     System.out.println("total subarrays : " +ts);
// }
//     public static void main(String[] args) {
//         int numbers[] = {2,4,6,8,10};
//         printSubarrays(numbers);
//     }
// }


// prefix sum 


public class subarrays {
    public static void printSubarrays(int[] numbers) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[numbers.length];

        // Compute the prefix sum array
        prefix[0] = numbers[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + numbers[i];
        }

        // Find the maximum subarray sum using the prefix sum array
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i; j < numbers.length; j++) {
                // Calculate the sum of subarray from index i to j
                currSum = i == 0 ? prefix[j] : prefix[j] - prefix[i - 1];

                // Update maxSum if currSum is greater
                if (currSum > maxSum) {
                    maxSum = currSum;
                }
            }
        }

        // Print the maximum sum of all subarrays
        System.out.println("Maximum Subarray Sum: " + maxSum);
    }



    public static void kadans(int numbers[]){
        int ms = Integer.MIN_VALUE;
        int cs = 0;

        for(int i=0; i<numbers.length; i++){
            cs = cs + numbers[i];
            if(cs<0){
                cs =0;
            }

            ms = Math.max(cs,ms);

        }
        System.out.println(" max sum : " + ms);

    }

    public static void main(String[] args) {
        // int numbers[] = {1, -2, 6, -1, 3};
        int numbers[] = {-2, -3, 4, -1, -2, 1,5,-3};
        kadans(numbers);
    }
}








// public class subarrays {
//     public static void printSubarrays(int[] numbers) {
//         int currSum = 0;
//         int max = Integer.MIN_VALUE;
    
//     for(int i=0; i<numbers.length; i++){
//         int start = i;
//         for(int j=i; j<numbers.length; j++){  
//             int end = j;
//             currSum = 0;
//             for(int k=start; k<=end; k++){
//                 // System.out.print(numbers[k]+"");
//                 currSum += numbers[k];
//             }
//             System.out.println(currSum);
//             if(max < currSum){
//                 max = currSum;
//             }
        
           

//         }
       
//     }
//     System.out.println("max subarrays : " + max);
// }


// public static void kadnas(int[] numbers){
//     int ms = Integer.MIN_VALUE;
//     int cs = 0;
//     for(int i=0; i<numbers.length; i++){
//         cs = cs + numbers[i];
//         if(cs<0){
//             cs = 0;

//         }
//         ms = Math.max(cs, ms);
//     }
// System.out.println("our ms is :"+ms);

// }
//     public static void main(String[] args) {
//         int numbers[] = {-2,-3,4,-1,-2,1,5,-3};
//         kadnas(numbers);
//     }
// }
