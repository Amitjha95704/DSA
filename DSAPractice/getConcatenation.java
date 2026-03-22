package DSAPractice;

import java.util.Arrays;

public class getConcatenation {
     public int[] getConcatenation(int[] nums){
        int n = nums.length;
        int[] result = new int[2*n];
        for(int i=0; i<n; i++){
            result[i] = nums[i];
            result[i+n] = nums[i];
        }
        return result;
     }
     public static void main(String[] args) {
        getConcatenation obj = new getConcatenation();
        int[] nums = {1,2,3};
        int[] result = obj.getConcatenation(nums);
        System.out.print(Arrays.toString(result));
     }
}
