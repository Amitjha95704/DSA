package Recurson;

public class firstOccurence {
    public static int firstOccure(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }
        if(arr[i] == key){
            return i;
        }
        return firstOccure(arr, key, i+1);
    }


    public static int Lastoccur(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }
        int isFound = Lastoccur(arr, key, i+1);
        if(isFound == -1 && arr[i] == key){
            return i;
        }
        return isFound;

    }
    public static void main(String[] args) {
        int arr[] = { 11,2,3,4,6,8,7,6,5};
        System.out.println(Lastoccur(arr, 6, 0));
        
    }
}
