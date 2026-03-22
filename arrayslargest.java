
    
    //     public class arrayslargest {
       
    //     public static int getLargest(int numbers[]) {
    //         int largest = Integer.MIN_VALUE;
    //         for(int i=0; i<numbers.length; i++){
    //         if(largest < numbers[i]){
    //             largest = numbers[i];
    //         }   
    //         }
    //         return largest;

    //     }
    //     public static void main(String[] args) {
    //         int numbers[] = {1,2,6,4,5,8};
    //         System.out.println("largest number is " +getLargest(numbers));
    //     }
       
        
    // }
   

    // for finding smallest number
    
    public class arrayslargest {
       
        public static int getSmallest(int numbers[]) {
            int smallest = Integer.MAX_VALUE;
            for(int i=0; i<numbers.length; i++){
            if(smallest > numbers[i]){
                smallest = numbers[i];
            }   
            }
            return smallest;

        }
        public static void main(String[] args) {
            int numbers[] = {1,2,6,4,0,5,8};
            System.out.println("smallest number is " +getSmallest(numbers));
        }
       
        
    }

