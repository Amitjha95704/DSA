// package ArrayList;

// import java.util.ArrayList;

// public class pairsum {
//     public static boolean pairsum1( ArrayList<Integer>num , int target){
//         // two pointer approach
//         int lp = 0;
//         int rp = num.size() - 1;

//         while(lp<rp){
//             int sum = num.get(lp) + num.get(rp);
//             if(sum == target){
//                return true;
//             } else if(sum < target){
//                 lp++;
//             } else{
//                 rp++;
//             }
//         }
//         return false;

//     }

//     // for rotated and sorted 
//     public static boolean pairsum2(ArrayList<Integer>num , int target){
//         int bp = -1;
//         int n = num.size();
//         for(int i=0; i<n; i++){
//             if(num.get(i) > num.get(i+1)){
//                 bp = i;
//                 break;
//             }   
//         }
//         int lp = bp+1;
//         int rp = bp;
        
//         while(lp != rp){
//             if(num.get(lp) + num.get(rp) == target){
//                 return true;
//             } else if(num.get(lp) + num.get(rp) < target){
//                 lp = (lp+1)%n;
//             } else{
//                 rp = (n+rp-1)%n;
//             }
//         }
//         return false;


//     }
//     public static void main(String[] args) {
//         ArrayList<Integer>num = new ArrayList<>();
//         // for pairsum1
//         // num.add(1);
//         // num.add(2);
//         // num.add(3);
//         // num.add(4);
//         // num.add(5);
//         // num.add(6);

//         // int target = 9;

//         num.add(11);
//         num.add(15);
//         num.add(6);
//         num.add(8);
//         num.add(9);
//         num.add(10);
//         int target = 16;
//         System.out.println(pairsum1(num, target));

//     }
// }


package ArrayList;

import java.util.ArrayList;

public class pairsum {
    public static boolean pairsum1(ArrayList<Integer> num, int target) {
        // Two pointer approach
        int lp = 0;
        int rp = num.size() - 1;

        while (lp < rp) {
            int sum = num.get(lp) + num.get(rp);
            if (sum == target) {
                return true;
            } else if (sum < target) {
                lp++;
            } else {
                rp--;  // Fix: Decrement instead of increment
            }
        }
        return false;
    }

    // For rotated and sorted array
    public static boolean pairsum2(ArrayList<Integer> num, int target) {
        int bp = -1;
        int n = num.size();
        // Find breaking point
        for (int i = 0; i < n; i++) {
            if (num.get(i) > num.get((i + 1) % n)) {  // Fix: Use modulo to prevent out-of-bounds
                bp = i;
                break;
            }
        }
        int lp = (bp + 1) % n;  // Left pointer starts from smallest
        int rp = bp;  // Right pointer starts from largest

        while (lp != rp) {
            int sum = num.get(lp) + num.get(rp);
            if (sum == target) {
                return true;
            } else if (sum < target) {
                lp = (lp + 1) % n;
            } else {
                rp = (n + rp - 1) % n;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ArrayList<Integer> num = new ArrayList<>();
        // Example for rotated sorted array
        num.add(11);
        num.add(15);
        num.add(6);
        num.add(8);
        num.add(9);
        num.add(10);
        int target = 16;

        // Test pairsum2 for rotated array
        System.out.println(pairsum2(num, target));  // Should print true
    }
}

