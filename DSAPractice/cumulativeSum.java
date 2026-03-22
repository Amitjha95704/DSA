package DSAPractice;

public class cumulativeSum {
    
        public int[] cumulative(int[] nums){
            int sum = 0;
            int n = nums.length;
            int[] result = new int[n];

            for(int i=0; i<n; i++){
                sum += nums[i];
                result[i] = sum;
            }
            return result;
        }
     public static void main(String[] args) {
        cumulativeSum obj = new cumulativeSum();
        int[] nums = {1, 2, 3, 4};
        int[] result = obj.cumulative(nums);
        System.out.print(java.util.Arrays.toString(result));  // Output: [1, 3, 6, 10]
    }
}
