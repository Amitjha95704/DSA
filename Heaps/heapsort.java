// package Heaps;

// public class heapsort {

//     public static void heapify(int arr[], int i , int size){
//         int left = 2*1+1;
//         int right = 2*i+2;
//         int maxIdx = i;

//         if(left < size && arr[left] > arr[maxIdx]){
//             maxIdx = left;
//         }

//         if(right < size && arr[right] > arr[maxIdx]){
//             maxIdx = right;
//         }

//         if(maxIdx != i){
//             // swap 
//             int temp = arr[i];
//             arr[i] = arr[maxIdx];
//             arr[maxIdx] = temp;

//             heapify(arr, maxIdx, size);
//         }
//     }
//     public static void heapS1(int arr[]){
//         // build - 1 maxheap
//         int n = arr.length;
//         for(int i=n/2-1; i>=0; i--){
//             heapify(arr, i, n);
//         }

//         // step -2 push largest at end
//         for(int i=n-1; i>=0; i-- ){
//             // swap(largest-first)
//             int temp = arr[0];
//             arr[0] = arr[i];
//             arr[i] = temp;

//             heapify(arr, 0, i);
//         }


//     }
//     public static void main(String[] args) {
//         int arr[] = {1,2,4,5,3};
//         heapS1(arr);
        
//         // print
//         for(int i =0; i<arr.length; i++){
//             System.out.print(arr[i] +" ");
//         }
//         System.out.println();

//     }
// }


package Heaps;

public class heapsort {

    // Heapify a subtree rooted at index i in a heap of size 'size'
    public static void heapify(int arr[], int i, int size) {
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        int maxIdx = i;

        // Check if left child is larger than root
        if (left < size && arr[left] > arr[maxIdx]) {
            maxIdx = left;
        }

        // Check if right child is larger than maxIdx
        if (right < size && arr[right] > arr[maxIdx]) {
            maxIdx = right;
        }

        // If maxIdx is not the root, swap and recursively heapify
        if (maxIdx != i) {
            int temp = arr[i];
            arr[i] = arr[maxIdx];
            arr[maxIdx] = temp;

            // Recursively heapify the affected subtree
            heapify(arr, maxIdx, size);
        }
    }

    // Perform heap sort
    public static void heapSort(int arr[]) {
        int n = arr.length;

        // Step 1: Build max-heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, i, n);
        }

        // Step 2: Extract elements from the heap
        for (int i = n - 1; i >= 0; i--) {
            // Move current root (largest) to the end
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            // Heapify the reduced heap
            heapify(arr, 0, i);
        }
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 4, 5, 3};
        heapSort(arr);

        // Print sorted array
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
