package HashSet;

import java.util.HashSet;

public class question1 {
    public static void main(String[] args) {
        int nums[] = {4,3,2,5,6,2,7,1};
        HashSet<Integer> hs = new HashSet<>();

        for(int i=0; i<nums.length; i++){
            hs.add(nums[i]);
        }
        
        System.out.println("ans = "+ hs.size());
    }
}
