import java.util.Arrays;

public class insertionsort {
    public static void insertionSort(int arr[]){
        for(int i=0; i<arr.length; i++){
            int j = i;
            while(j>0 && arr[j] < arr[j-1]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;

                j--;

            }

        }
    }
    public static void main(String[] args) {
        int arr[] = {8,2,6,3,5,1};
        // insertionSort(arr);
        Arrays.sort(arr);
        for(int val:arr){
            System.out.print(val +" ");

        }
    }
}
