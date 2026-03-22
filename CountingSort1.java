// public class countingsort {
//     public static void basiccountingsort(int arr[]){
//         int largest = Integer.MAX_VALUE;
//         for(int i=0; i<arr.length; i++){
//             largest = Math.max(largest, arr[i]);
//         }

//         int count[] = new int[largest+1];
//         for(int i=0; i<arr.length; i++){
//             count[arr[i]]++;

//         }

//         int j=0;
//         for(int i=0; i<count.length; i++){
//             while(count[i] >0){
//                 arr[j] = i;
//                 j++;
//                 count[i]--;
//             }
//         }


//     }

//     public static void printArray(int arr[]) {
//         for(int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i] + " ");
//         }
//         System.out.println();
//     }
    


//     public static void main(String[] args) {
//         int arr[] = {4,1,3,2,1,3,1,5};
//         basiccountingsort(arr);
//         printArray(arr);

//     }
// }


public class CountingSort1 {
    public static void basicCountingSort(int arr[]) {
        // Find the largest element in the array
        int largest = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++) {
            largest = Math.max(largest, arr[i]);
        }

        // Create a count array to store the frequency of each value
        int count[] = new int[largest + 1];
        for(int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }

        // Overwrite the input array with sorted values
        int j = 0;
        for(int i = 0; i < count.length; i++) {
            while(count[i] > 0) {
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    public static void printArray(int arr[]) {
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = {4, 1, 3, 2, 1, 3, 1, 5};
        basicCountingSort(arr);
        printArray(arr);
    }
}
