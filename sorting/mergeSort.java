// package sorting;

// public class mergeSort {
//     public static void printArr(int arr[]) {
//         for(int i=0; i<=arr.length; i++){
//             System.out.print(arr[i] + " ");
//         }
//         System.out.println();
//     }

//     public static void msort(int arr[], int si, int ei){
//         if(si >= ei){
//             return;
//         }

//         // kaam
//         int mid = si +(ei-si)/2;
//         msort(arr, si, mid); // left
//         msort(arr, mid+1, ei); // right
//         merge(arr,si,mid,ei);

//     }

//     public static void merge(int arr[], int si, int mid, int ei){
//         int temp[] = new int[ei-si+1];
//         int i = si;
//         int j = mid+1;
//         int k = 0;

//         while(i <= mid && j <= ei){
//             if(arr[i] < arr[j]){
//                 temp[k] = arr[i];
//                 i++;
//             } else {
//                 temp[k] = arr[j];
//                 j++;
//             }
//             k++;
//         }

//         // left part
//         while(i <= mid){
//             temp[k++] = arr[i++];
//         }

//         // right part
//         while(j <= ei){
//             temp[k++] = arr[j++];
//         }

//         // copy temo to riginal arr

//         for(k=0, i=si; k<temp.length; k++, i++){
//             arr[i] = temp[k];
//         }
//     }


//     public static void main(String[] args) {
//         int arr[] = {6,3,9,5,2,8};
//         msort(arr, 0, arr.length-1);
//         printArr(arr);
//     }
// }


package sorting;

public class mergeSort {
    public static void printArr(int arr[]) {
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void msort(int arr[], int si, int ei) {
        if(si >= ei) {
            return;
        }

        // find the mid point
        int mid = si + (ei - si) / 2;

        // recursively sort the left and right halves
        msort(arr, si, mid); // left
        msort(arr, mid + 1, ei); // right

        // merge the two sorted halves
        merge(arr, si, mid, ei);
    }

    public static void merge(int arr[], int si, int mid, int ei) {
        // temporary array to hold the merged result
        int temp[] = new int[ei - si + 1];
        int i = si;
        int j = mid + 1;
        int k = 0;

        // merge the two sorted subarrays
        while(i <= mid && j <= ei) {
            if(arr[i] < arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        // copy the remaining elements from the left subarray, if any
        while(i <= mid) {
            temp[k++] = arr[i++];
        }

        // copy the remaining elements from the right subarray, if any
        while(j <= ei) {
            temp[k++] = arr[j++];
        }

        // copy the merged elements back to the original array
        for(k = 0, i = si; k < temp.length; k++, i++) {
            arr[i] = temp[k];
        }
    }

    public static void main(String[] args) {
        int arr[] = {6, 3, 9, 5, 2, 8};
        msort(arr, 0, arr.length - 1);
        printArr(arr);
    }
}
