// binary search

public class binary {
    public static int binarySearch(int numbers[], int key) {
        int start = 0, end = numbers.length - 1;


        // binry search
        while (start <= end) {
            int mid = (start + end)/2;

            if(numbers[mid]==key){
                return mid;
            } 
            if(numbers[mid] < key){
               start = mid + 1;
            } else {
                end = mid - 1;
            }

        }
        return -1;

        // linear search
    //     for(int i=0; i<=numbers.length; i++){
    //         if(numbers[i] == key){
    //             return i;
    //         }
    //     }
    //     return -1;

    }

    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,10,12,14};
        int key = 14;

        System.out.println("binary index : " + binarySearch(numbers, key));

        // linear search
        // int index = binarySearch(numbers, key);
        // if(index == -1){
        //     System.out.println("not found");
        // }else{
        //     System.out.println("binary index is :" + index);
        // }
        

    }
}
